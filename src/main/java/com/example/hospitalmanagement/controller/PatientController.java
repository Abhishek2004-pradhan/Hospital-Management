package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.dto.PatientDTO;
import com.example.hospitalmanagement.repository.PatientRepository;
import com.example.hospitalmanagement.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    //CREATE PATIENT

    @PostMapping
    public ResponseEntity<PatientDTO>  createPatient (@RequestBody PatientDTO patientDTO){

        PatientDTO savedPatient = patientService.createPatient(patientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPatient);
    }

    // GET PATIENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<PatientDTO> getPatientById(@PathVariable Long id) {

        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }
}




