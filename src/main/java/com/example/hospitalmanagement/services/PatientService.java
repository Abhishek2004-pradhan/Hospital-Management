package com.example.hospitalmanagement.services;

import com.example.hospitalmanagement.dto.PatientDTO;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientDTO createPatient (PatientDTO dto){
        Patient patient = new Patient();

        patient.setFirstName(dto.getFirstName());
        patient.setLastName(dto.getLastName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setMobileNo(dto.getMobileNo());
        patient.setEmail(dto.getEmail());
        patient.setAddress(dto.getAddress());
        patient.setRegisteredDate(LocalDate.now());

        Patient SavedPatient = patientRepository.save(patient);

        return mapToDTO(SavedPatient);
    }


//Read patient by id
    public PatientDTO getPatientById (Long id){
        Patient patient = patientRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Patient not found with id:" + id));

        return mapToDTO (patient);

    }



    //DTO MAPPER

    private PatientDTO mapToDTO(Patient patient) {

        PatientDTO dto = new PatientDTO();

        dto.setId(patient.getId());
        dto.setFirstName(patient.getFirstName());
        dto.setLastName(patient.getLastName());
        dto.setAge(patient.getAge());
        dto.setGender(patient.getGender());
        dto.setMobileNo(patient.getMobileNo());
        dto.setEmail(patient.getEmail());
        dto.setAddress(patient.getAddress());
        dto.setRegisteredDate(patient.getRegisteredDate());

        return dto;
    }
}
