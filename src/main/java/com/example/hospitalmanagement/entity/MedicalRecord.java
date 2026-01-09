package com.example.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "medical_records")
@Getter
@Setter
@NoArgsConstructor


public class MedicalRecord {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  private String diagnosis;

  private String notes;

  private LocalDate recordDate;

  // manyRecord -> onePatient

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name= "patient_id" , nullable = false)
    private Patient patient;


}
