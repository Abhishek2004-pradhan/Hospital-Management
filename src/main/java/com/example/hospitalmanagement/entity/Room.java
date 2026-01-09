package com.example.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;

    private String type; // ICU, GENERAL, PRIVATE

    private Boolean available = true;

    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
    private List<Patient> patients = new ArrayList<>();
}
