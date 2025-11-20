package com.patient.appointment.model;
import jakarta.persistence.*;import java.time.LocalDate;import java.time.LocalTime;
@Entity
public class Availability{
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long doctorId; private LocalDate date; private LocalTime startTime; private LocalTime endTime; private int slotMinutes;
    public Availability(){}
    public Long getId(){return id;} public Long getDoctorId(){return doctorId;} public void setDoctorId(Long d){this.doctorId=d;} public LocalDate getDate(){return date;} public void setDate(LocalDate dt){this.date=dt;} public LocalTime getStartTime(){return startTime;} public void setStartTime(LocalTime t){this.startTime=t;} public LocalTime getEndTime(){return endTime;} public void setEndTime(LocalTime t){this.endTime=t;} public int getSlotMinutes(){return slotMinutes;} public void setSlotMinutes(int m){this.slotMinutes=m;}
}