package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassRoomResponse {

    private Long classroom_id;
    private String class_name;
    private String stream;
    private TeacherResponse teacher;


}
