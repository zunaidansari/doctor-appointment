package com.patient.appointment.controller;

import com.patient.appointment.model.Appointment;
import com.patient.appointment.repository.AppointmentRepository;
import com.patient.appointment.service.SimpleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository apptRepo;

    @Autowired
    private SimpleAuthService auth;

    /**
     * Book an appointment.
     * Required header: Authorization : <token>
     * Body: { "doctorId": "...", "date": "YYYY-MM-DD", "time": "HH:MM:SS" }
     */
    @PostMapping
    public Appointment book(@RequestHeader("Authorization") String token,
                            @RequestBody Map<String, String> body) {
        Long patientId = auth.getPatientId(token);
        if (patientId == null) throw new RuntimeException("Unauthorized");

        Appointment a = new Appointment();
        a.setPatientId(patientId);
        a.setDoctorId(Long.valueOf(body.get("doctorId")));
        a.setDate(LocalDate.parse(body.get("date")));
        a.setTime(LocalTime.parse(body.get("time")));
        return apptRepo.save(a);
    }

    /**
     * Get current patient's appointments.
     * Required header: Authorization : <token>
     */
    @GetMapping("/mine")
    public List<Appointment> mine(@RequestHeader("Authorization") String token) {
        Long patientId = auth.getPatientId(token);
        if (patientId == null) throw new RuntimeException("Unauthorized");
        return apptRepo.findByPatientId(patientId);
    }

    /**
     * Cancel an appointment by id.
     * Required header: Authorization : <token>
     */
    @DeleteMapping("/{id}")
    public void cancel(@RequestHeader("Authorization") String token,
                       @PathVariable Long id) {
        Long patientId = auth.getPatientId(token);
        if (patientId == null) throw new RuntimeException("Unauthorized");

        Optional<Appointment> opt = apptRepo.findById(id);
        if (opt.isEmpty()) return; // nothing to do

        Appointment a = opt.get();
        if (!a.getPatientId().equals(patientId)) throw new RuntimeException("Forbidden");
        apptRepo.deleteById(id);
    }
}
