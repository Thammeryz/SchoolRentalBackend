package com.RentalBook.RentalBook.model;

import com.RentalBook.RentalBook.model.enums.BookCondition;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "rental_tb")
public class Rental {
    @Id
    @GeneratedValue
    private Long rental_id;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "book_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Book book;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Student student;

    private LocalDateTime issuedAt = LocalDateTime.now();
    private LocalDate dueDate;

    private LocalDateTime returnedAt;
    private boolean returned;

    private Double penalty;
    private String penaltyReason;

    @Enumerated(EnumType.STRING)
    private BookCondition bookCondition;

    private boolean penaltyPaid = false;


}

