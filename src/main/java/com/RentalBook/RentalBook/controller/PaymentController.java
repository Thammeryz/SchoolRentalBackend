package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.dto.PaymentRequest;
import com.RentalBook.RentalBook.model.Payment;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay-penalty")
    public ResponseEntity<Payment> payPenalty(@RequestBody PaymentRequest request) {
        Payment payment = paymentService.processPenaltyPayment(
                request.getRental_id(),
                request.getAmount().doubleValue(), // Convert BigDecimal to Double
                request.getPaymentMethod()
        );
        return ResponseEntity.ok(payment);
    }

        @GetMapping("/student-history/{studentId}")
    public ResponseEntity<List<Rental>> getStudentPenalties(@PathVariable Long studentId) {
        List<Rental> penalties = paymentService.getStudentPenalties(studentId);
        return ResponseEntity.ok(penalties);
    }
    // Read all payments
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

//    // Update payment
//    @PutMapping("/{id}")
//    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
//        return paymentService.getPaymentById(id)
//                .map(existing -> {
//                    payment.setPayment_id(id);
//                    return ResponseEntity.ok(paymentService.savedPayment(payment));
//                })
//                .orElse(ResponseEntity.notFound().build());
//    }

    // Delete payment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Custom Queries

    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalPayment() {
        return ResponseEntity.ok(paymentService.getTotalPayment());
    }

    @GetMapping("/lost")
    public ResponseEntity<List<Payment>> getPaymentsForLostBooks() {
        return ResponseEntity.ok(paymentService.getPaymentsForLostBooks());
    }

    @GetMapping("/damaged")
    public ResponseEntity<List<Payment>> getPaymentsForDamagedBooks() {
        return ResponseEntity.ok(paymentService.getPaymentsForDamagedBooks());
    }

    @GetMapping("/lost/total")
    public ResponseEntity<BigDecimal> getTotalPaymentForLostBooks() {
        return ResponseEntity.ok(paymentService.getTotalPaymentForLostBooks());
    }

    @GetMapping("/damaged/total")
    public ResponseEntity<BigDecimal> getTotalPaymentForDamagedBooks() {
        return ResponseEntity.ok(paymentService.getTotalPaymentForDamagedBooks());
    }
}