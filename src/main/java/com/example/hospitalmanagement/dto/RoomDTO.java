package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class RoomDTO {

    private Long id;

    private String roomNumber;

    private String type; // ICU, GENERAL, PRIVATE

    private Boolean available = true;

    private List<Long> patientIds = new ArrayList<>(); // references to patients
}

