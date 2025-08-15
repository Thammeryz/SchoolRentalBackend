package com.RentalBook.RentalBook.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookAllocationRequest {
    private Long head_id;
    private Long teacher_id;
    private Long book_id;
    private int quantityAllocated;


}
