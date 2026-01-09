package com.example.hospitalmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor

public class DepartmentDTO {
    private Long id;

    private String name;

    private String description;
    // Doctor IDs
    private List<Long> doctorIds;

    // Doctor Names
    private List<String> doctorNames;

}
