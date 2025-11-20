package com.patient.appointment.model;
import jakarta.persistence.*;
@Entity
public class Patient{
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true) private String username;
    private String passwordHash;
    public Patient(){}
    public Patient(String username,String passwordHash){this.username=username;this.passwordHash=passwordHash;}
    public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String u){this.username=u;} public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String p){this.passwordHash=p;}
}