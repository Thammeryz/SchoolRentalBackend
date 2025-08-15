package com.RentalBook.RentalBook.model;

import com.RentalBook.RentalBook.model.enums.BookCategory;
import jakarta.persistence.*;
import jdk.jfr.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Locale;
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "book_tb")
public class Book extends Trails{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long book_id;

    @Column(unique = true)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    private String publisher;
    private Integer publicationYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "book_category")
    private BookCategory book_category;

    @Column(nullable = false)
    private Integer totalQuantity = 1;

    @Column(nullable = false)
    private Integer availableQuantity = 1;

//    @ManyToOne
//    @JoinColumn(name = "school_id")
//    private School school;

}