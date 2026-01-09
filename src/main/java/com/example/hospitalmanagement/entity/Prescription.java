package com.example.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


@Entity
    @Table(name = "prescriptions")
    @Getter
    @Setter
    @NoArgsConstructor
    public  class Prescription {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String remarks;

        private LocalDate prescriptionDate;

        // One prescription → One appointment
        @OneToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "appointment_id", nullable = false, unique = true)
        private Appointment appointment;

        @ManyToMany
        @JoinTable(
                name = "prescription_medications",
                joinColumns = @JoinColumn(name = "prescription_id"),
                inverseJoinColumns = @JoinColumn(name = "medication_id")
        )
        private Set<Medication> medications = new HashSet<>();

    }


