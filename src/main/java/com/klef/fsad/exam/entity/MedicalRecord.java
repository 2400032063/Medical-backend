package com.klef.fsad.exam.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "medical_records")
public class MedicalRecord {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    private String diagnosis;
    private String date;
    private String doctorName;
    private String notes;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}