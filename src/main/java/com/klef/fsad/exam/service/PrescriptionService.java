package com.klef.fsad.exam.service;
import com.klef.fsad.exam.entity.Prescription;
import java.util.List;

public interface PrescriptionService {
    Prescription addPrescription(Prescription prescription);
    List<Prescription> getPatientPrescriptions(Long patientId);
}