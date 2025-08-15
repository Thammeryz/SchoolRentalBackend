package com.RentalBook.RentalBook.dto;

import com.RentalBook.RentalBook.model.enums.BookCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponse {
    private Long book_id;
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private Integer publicationYear;
    private String bookCategory;
    private Integer totalQuantity = 1;
    private Integer availableQuantity = 1;
    private SchoolResponse school;
}
