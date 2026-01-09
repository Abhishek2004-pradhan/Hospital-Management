package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class PrescriptionDTO {

    private Long id;

    private String remarks;

    private LocalDate prescriptionDate;

    private Long appointmentId;  // reference to appointment

    private Set<Long> medicationIds = new HashSet<>(); // references to medications
}

