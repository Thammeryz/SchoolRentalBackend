package com.RentalBook.RentalBook.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private Long payment_id;
    private RentalResponse rental;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod; // CASH

}
