package com.RentalBook.RentalBook.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payment_tb")
public class Payment  extends Trails{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long payment_id;

    @ManyToOne
    @JoinColumn(name = "rental_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Rental rental;

    private BigDecimal amount;
    private LocalDate paymentDate;
    private String ControlNumber;
    private String paymentMethod; // CASH
}
