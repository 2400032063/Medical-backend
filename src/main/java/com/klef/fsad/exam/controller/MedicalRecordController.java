package com.klef.fsad.exam.controller;
import com.klef.fsad.exam.entity.MedicalRecord;
import com.klef.fsad.exam.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/records")
@CrossOrigin(origins = "*")
public class MedicalRecordController {
    @Autowired private MedicalRecordRepository repo;
    @GetMapping("/patient/{id}")
    public List<MedicalRecord> get(@PathVariable Long id) { return repo.findByPatientId(id); }
}