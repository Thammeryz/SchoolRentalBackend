package com.RentalBook.RentalBook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private Long payment_id;
    private Long rental_id;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;
}
