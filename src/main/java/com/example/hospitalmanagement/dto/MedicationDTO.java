package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MedicationDTO {

    private Long id;
    private String name;
    private String dosage;
    private String frequency;
}

