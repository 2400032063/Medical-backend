package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
    // This allows the frontend to fetch appointments for a specific logged-in patient
    List<AppointmentEntity> findByPatientId(Long patientId);
}