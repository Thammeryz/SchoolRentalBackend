package com.RentalBook.RentalBook.dto;

import com.RentalBook.RentalBook.model.enums.BookCondition;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RentalResponse {
    private Long rental_id;
    private TeacherResponse  teacher;
    private BookResponse book;
    private StudentResponse student;
    private LocalDateTime issuedAt;
    private LocalDate dueDate;
    private LocalDateTime returnedAt;
    private boolean returned;
    private Double penalty;
    private String penaltyReason;
    private String bookCondition;
    private boolean penaltyPaid;

}
