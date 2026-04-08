package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.AppointmentEntity;
import com.klef.fsad.exam.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public AppointmentEntity bookAppointment(AppointmentEntity appointment) {
        appointment.setStatus("PENDING");
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<AppointmentEntity> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }
}