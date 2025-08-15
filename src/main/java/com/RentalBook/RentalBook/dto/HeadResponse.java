package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HeadResponse {
    private Long head_id;
    private Long user_id;
    private SchoolResponse school;
}
