package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Payment;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.repository.PaymentRepository;
import com.RentalBook.RentalBook.repository.RentalRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;

    @Transactional
    public Payment processPenaltyPayment(Long rentalId, Double amount, String paymentMethod) {
        // Validate rental exists
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found with id: " + rentalId));

        // Check if rental has a penalty
        if (rental.getPenalty() == null || rental.getPenalty() <= 0) {
            throw new RuntimeException("This rental has no penalty to pay");
        }

        // Validate payment amount
        if (amount < rental.getPenalty()) {
            throw new RuntimeException("Payment amount must be at least " + rental.getPenalty());
        }

        // Create payment record
        Payment payment = new Payment();
        payment.setRental(rental);
        payment.setAmount(BigDecimal.valueOf(amount));
        payment.setPaymentDate(LocalDate.now());
        payment.setPaymentMethod(paymentMethod);
        Payment savedPayment = paymentRepository.save(payment);

        // Update rental status
        rental.setPenaltyPaid(true);
        rentalRepository.save(rental);

        return savedPayment;
    }


        public List<Rental> getStudentPenalties(Long studentId) {
        return rentalRepository.findByStudentStdIdAndPenaltyPaidFalse(studentId);
    }
    // Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get payment by ID
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    // Delete payment
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }


    // Custom queries
    public BigDecimal getTotalPayment() {
        return paymentRepository.findTotalPayment();
    }

    public List<Payment> getPaymentsForLostBooks() {
        return paymentRepository.findPaymentsForLostBooks();
    }

    public List<Payment> getPaymentsForDamagedBooks() {
        return paymentRepository.findPaymentsForDamagedBooks();
    }

    public BigDecimal getTotalPaymentForLostBooks() {
        return paymentRepository.findTotalPaymentForLostBooks();
    }

    public BigDecimal getTotalPaymentForDamagedBooks() {
        return paymentRepository.findTotalPaymentForDamagedBooks();
    }


}