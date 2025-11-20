package com.patient.appointment.model;
import jakarta.persistence.*;import java.time.LocalDate;import java.time.LocalTime;
@Entity
public class Appointment{
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long patientId; private Long doctorId; private LocalDate date; private LocalTime time;
    public Appointment(){}
    public Long getId(){return id;} public Long getPatientId(){return patientId;} public void setPatientId(Long p){this.patientId=p;} public Long getDoctorId(){return doctorId;} public void setDoctorId(Long d){this.doctorId=d;} public LocalDate getDate(){return date;} public void setDate(LocalDate dt){this.date=dt;} public LocalTime getTime(){return time;} public void setTime(LocalTime t){this.time=t;}
}