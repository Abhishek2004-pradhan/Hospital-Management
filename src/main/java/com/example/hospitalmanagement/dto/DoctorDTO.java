package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class DoctorDTO {
    private Long id;

    private String firstName;
    private String lastName;

    private String specialization;

    private String phone;
    private String email;

    private int yearOFExperience;

    private boolean active;

}
