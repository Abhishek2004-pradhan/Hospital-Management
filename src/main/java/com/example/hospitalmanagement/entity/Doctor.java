package com.example.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Cascade;

@Entity
@Table(name="doctor")
@Setter
@Getter
@NoArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
     private Long id;

    private String firstName;
    private String lastName;

    private String specialization;

    private String phone;
    private String email;

    private int yearOFExperience;

    private boolean active;

    //many doctor -> one department
    @ManyToOne(fetch = FetchType.LAZY )
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;



}
