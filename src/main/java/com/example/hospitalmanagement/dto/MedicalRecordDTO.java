package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class MedicalRecordDTO {

    private Integer id;
    private String diagnosis;
    private String notes;
    private LocalDate recordDate;

    // Patient info
    private Long patientId;
    private String patientName;
}
