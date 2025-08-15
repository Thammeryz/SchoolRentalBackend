package com.RentalBook.RentalBook.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherResponse {

    private Long teacher_id;;
    private UserResponse user;
    private SchoolResponse school;
}
