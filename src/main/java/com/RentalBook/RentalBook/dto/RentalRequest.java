package com.RentalBook.RentalBook.dto;

import com.RentalBook.RentalBook.model.Book;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.enums.BookCondition;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RentalRequest {
    private Long teacher_id;
    private Long book_id;
    private Long student_id;

    private LocalDateTime issuedAt;
    private LocalDate dueDate;
    private LocalDateTime returnedAt;
    private boolean returned;
    private Double penalty;
    private String penaltyReason;
    private String bookCondition;

    private boolean penaltyPaid;
}

