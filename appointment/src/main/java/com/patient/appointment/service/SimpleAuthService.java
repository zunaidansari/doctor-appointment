package com.patient.appointment.service;

import org.springframework.stereotype.Service;
import java.util.Map;import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SimpleAuthService{
    private Map<String, Long> sessions = new ConcurrentHashMap<>();
    public String createToken(Long patientId){ String t = UUID.randomUUID().toString(); sessions.put(t, patientId); return t; }
    public Long getPatientId(String token){ return sessions.get(token); }
    public void invalidate(String token){ sessions.remove(token); }
}