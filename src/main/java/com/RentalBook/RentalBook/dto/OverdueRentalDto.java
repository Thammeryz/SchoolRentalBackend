package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OverdueRentalDto {
    private Long bookId;
    private String className;
    private String title;
    private LocalDate dueDate;
}
