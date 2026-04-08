package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.entity.Prescription; // Make sure Prescription.java is in the 'entity' folder
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @PostMapping("/add")
    public String addPrescription(@RequestBody Prescription prescription) {
        System.out.println("Received: " + prescription.getMedicineName());
        return "Success: Prescription for " + prescription.getMedicineName() + " added!";
    }
}