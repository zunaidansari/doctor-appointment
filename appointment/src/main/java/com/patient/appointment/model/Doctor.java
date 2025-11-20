package com.patient.appointment.model;
import jakarta.persistence.*;
@Entity
public class Doctor{
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String name; private String specialization;
    public Doctor(){}
    public Doctor(String name,String specialization){this.name=name;this.specialization=specialization;}
    public Long getId(){return id;} public String getName(){return name;} public String getSpecialization(){return specialization;} public void setName(String n){this.name=n;} public void setSpecialization(String s){this.specialization=s;}
}