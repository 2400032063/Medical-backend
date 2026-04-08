package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.entity.AppointmentEntity;
import com.klef.fsad.exam.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping("/book")
    public AppointmentEntity book(@RequestBody AppointmentEntity appointment) {
        return appointmentRepository.save(appointment);
    }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentEntity> getByPatient(@PathVariable Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }
}