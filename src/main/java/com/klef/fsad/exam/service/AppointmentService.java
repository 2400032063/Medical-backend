package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.AppointmentEntity;
import java.util.List;

public interface AppointmentService {
    AppointmentEntity bookAppointment(AppointmentEntity appointment);
    List<AppointmentEntity> getPatientAppointments(Long patientId);
}