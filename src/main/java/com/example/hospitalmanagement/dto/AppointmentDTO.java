package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class AppointmentDTO {

    private Long id;
    private LocalDateTime appointTime;

    // Patient info
    private Long patientId;
    private String patientName;

    // Doctor info
    private Long doctorId;
    private String doctorName;

    // Optional relations
    private Long prescriptionId;
    private Long billingId;
}

