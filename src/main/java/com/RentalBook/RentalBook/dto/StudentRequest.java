package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {
    private String  studentCode;
    private String fullName;
    private String address;
    private LocalDate dateOfBirth;
    private String gender;
    private String parentName;
    private String parentPhone;
    private Long classroom;

}
