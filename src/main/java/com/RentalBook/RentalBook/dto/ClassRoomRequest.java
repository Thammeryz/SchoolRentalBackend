package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassRoomRequest {
    private  String class_name;
    private  String stream;
    private Long teacher_id;
    private List<StudentResponse> students;
}
