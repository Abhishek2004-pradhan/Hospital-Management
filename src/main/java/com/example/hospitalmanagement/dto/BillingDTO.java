package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class BillingDTO {

    private Long id;
    private Double amount;
    private String paymentStatus;
    private LocalDate billingDate;

    // Appointment info
    private Long appointmentId;

    // Patient & Doctor info
    private String patientName;
    private String doctorName;
}

