package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SchoolResponse {
    private Long school_id;
    private String school_name;
    private String code;
    private String location;

}
