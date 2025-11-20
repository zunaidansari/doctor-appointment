package com.patient.appointment.controller;

import com.patient.appointment.model.Patient;
import com.patient.appointment.repository.PatientRepository;
import com.patient.appointment.service.SimpleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController{
    @Autowired PatientRepository patientRepo; @Autowired SimpleAuthService auth;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();


    @PostMapping("/signup")
    public Patient signup(@RequestBody Map<String,String> body){
        String username = body.get("username"); String password = body.get("password");
        if(patientRepo.findByUsername(username).isPresent()) throw new RuntimeException("username taken");
        Patient p = new Patient(username, encoder.encode(password));
        return patientRepo.save(p);
    }


    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Map<String,String> body){
        var opt = patientRepo.findByUsername(body.get("username"));
        if(opt.isEmpty()) throw new RuntimeException("invalid");
        Patient p = opt.get(); if(!encoder.matches(body.get("password"), p.getPasswordHash())) throw new RuntimeException("invalid");
        String token = auth.createToken(p.getId());
        return Map.of("token", token, "patientId", p.getId());
    }
}