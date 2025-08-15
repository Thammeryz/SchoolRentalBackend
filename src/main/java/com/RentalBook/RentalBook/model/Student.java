package com.RentalBook.RentalBook.model;

import com.RentalBook.RentalBook.model.enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "student_tb")
public class Student extends Trails{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long std_id;

    @Column(unique = true, nullable = false)
    private String studentCode;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String address;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String parentName;
    private String parentPhone;

    @ManyToOne
    @JoinColumn(name = "classroom_id", referencedColumnName = "classroom_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Classroom classroom;

    private boolean isActive = true;

    @Column(length = 500)
    private String disableReason;




}