package com.nour.employe.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String posCode;
    private String PosName;
}
