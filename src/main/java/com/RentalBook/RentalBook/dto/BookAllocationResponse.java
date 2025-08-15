package com.RentalBook.RentalBook.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookAllocationResponse {
    private Long allocation_id;
    private HeadResponse head;
    private TeacherResponse teacher;
    private BookResponse book;
    private int quantityAllocated;
    private LocalDate allocationDate;

}
