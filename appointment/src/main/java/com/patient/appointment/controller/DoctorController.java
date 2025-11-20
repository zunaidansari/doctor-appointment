package com.patient.appointment.controller;

import com.patient.appointment.model.Availability;
import com.patient.appointment.model.Doctor;
import com.patient.appointment.model.Appointment;
import com.patient.appointment.repository.DoctorRepository;
import com.patient.appointment.repository.AvailabilityRepository;
import com.patient.appointment.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepo;
    private final AvailabilityRepository availabilityRepo;
    private final AppointmentRepository appointmentRepo;

    @Autowired
    public DoctorController(
            DoctorRepository doctorRepo,
            AvailabilityRepository availabilityRepo,
            AppointmentRepository appointmentRepo
    ) {
        this.doctorRepo = doctorRepo;
        this.availabilityRepo = availabilityRepo;
        this.appointmentRepo = appointmentRepo;
    }

    // ---------------------------------------------------------
    // 1. List all doctors
    // ---------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Doctor>> list() {
        return ResponseEntity.ok(doctorRepo.findAll());
    }

    // ---------------------------------------------------------
    // 2. Create a Doctor (simple, no auth)
    // ---------------------------------------------------------
    @PostMapping
    public ResponseEntity<Doctor> create(@RequestBody Doctor d) {
        Doctor saved = doctorRepo.save(d);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ---------------------------------------------------------
    // 3. Add availability for a doctor
    // ---------------------------------------------------------
    @PostMapping("/{doctorId}/availability")
    public ResponseEntity<?> addAvailability(
            @PathVariable Long doctorId,
            @RequestBody Map<String, String> body
    ) {
        try {
            Availability a = new Availability();
            a.setDoctorId(doctorId);
            a.setDate(LocalDate.parse(body.get("date")));
            a.setStartTime(LocalTime.parse(body.get("startTime")));
            a.setEndTime(LocalTime.parse(body.get("endTime")));
            a.setSlotMinutes(Integer.parseInt(body.get("slotMinutes")));

            Availability saved = availabilityRepo.save(a);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid data: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // 4. Get Available Slots
    // ---------------------------------------------------------
    @GetMapping("/{doctorId}/slots")
    public ResponseEntity<?> getSlots(
            @PathVariable Long doctorId,
            @RequestParam String date
    ) {
        LocalDate d = LocalDate.parse(date);

        List<Availability> availabilityList =
                availabilityRepo.findByDoctorIdAndDate(doctorId, d);

        List<Appointment> bookedAppointments =
                appointmentRepo.findByDoctorIdAndDate(doctorId, d);

        List<String> availableSlots = new ArrayList<>();

        for (Availability a : availabilityList) {
            LocalTime t = a.getStartTime();

            // Generate slots from availability
            while (!t.isAfter(a.getEndTime().minusMinutes(a.getSlotMinutes()))) {

                LocalTime slotStart = t;

                boolean isBooked = bookedAppointments.stream()
                        .anyMatch(app -> app.getTime().equals(slotStart));

                if (!isBooked) {
                    availableSlots.add(slotStart.toString());
                }

                t = t.plusMinutes(a.getSlotMinutes());
            }
        }

        return ResponseEntity.ok(availableSlots);
    }
}
