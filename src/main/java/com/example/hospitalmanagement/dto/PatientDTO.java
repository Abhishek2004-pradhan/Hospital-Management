package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor

public class PatientDTO {
    private Long id;

    private Integer age;

    private String firstName ;
    private String lastName;

    private String mobileNo ;

    private String gender ;

    private String email;

    private String address;

    private LocalDate registeredDate;
}
