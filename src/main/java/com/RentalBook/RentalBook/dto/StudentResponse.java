package com.RentalBook.RentalBook.dto;

import com.RentalBook.RentalBook.model.enums.Gender;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponse {
    private Long std_id;
    private Long studentCode;
    private String fullName;
    private String address;
    private LocalDate dateOfBirth;
    private String gender;

    private String parentName;
    private String parentPhone;

    @JsonIgnore
    private ClassRoomResponse classroom;
}
