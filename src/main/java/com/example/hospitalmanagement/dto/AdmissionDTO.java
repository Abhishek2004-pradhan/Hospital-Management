package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class AdmissionDTO {

    private Long id;

    private Long patientId;   // reference to patient

    private Long roomId;      // reference to room

    private LocalDate admissionDate;

    private LocalDate dischargeDate;

    private String status;    // "Admitted", "Discharged"

    private String notes;
}
