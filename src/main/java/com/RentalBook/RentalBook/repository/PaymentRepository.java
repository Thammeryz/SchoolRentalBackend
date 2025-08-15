package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // 1. 🔢 Total amount of all payments
    @Query(value = "SELECT COALESCE(SUM(amount), 0) FROM payment_tb", nativeQuery = true)
    BigDecimal findTotalPayment();

    // 2. 📕 Payments for LOST books based on bookCondition enum
    @Query(value = """
        SELECT * FROM payment_tb p
        JOIN rental_tb r ON p.rental_id = r.rental_id
        WHERE r.book_condition = 'LOST'
    """, nativeQuery = true)
    List<Payment> findPaymentsForLostBooks();

    // 3. 📘 Payments for DAMAGED books based on bookCondition enum
    @Query(value = """
        SELECT * FROM payment_tb p
        JOIN rental_tb r ON p.rental_id = r.rental_id
        WHERE r.book_condition = 'DAMAGED'
    """, nativeQuery = true)
    List<Payment> findPaymentsForDamagedBooks();

    // ✅ Optional: Total amount only for LOST books
    @Query(value = """
        SELECT COALESCE(SUM(p.amount), 0)
        FROM payment_tb p
        JOIN rental_tb r ON p.rental_id = r.rental_id
        WHERE r.book_condition = 'LOST'
    """, nativeQuery = true)
    BigDecimal findTotalPaymentForLostBooks();

    // ✅ Optional: Total amount only for DAMAGED books
    @Query(value = """
        SELECT COALESCE(SUM(p.amount), 0)
        FROM payment_tb p
        JOIN rental_tb r ON p.rental_id = r.rental_id
        WHERE r.book_condition = 'DAMAGED'
    """, nativeQuery = true)
    BigDecimal findTotalPaymentForDamagedBooks();

    @Query(value = """
    SELECT * FROM payment_tb p
    JOIN rental_tb r ON p.rental_id = r.rental_id
    WHERE r.student_id = ?1
""", nativeQuery = true)
    List<Payment> getPaymentsByStudentId(Long studentId);

    @Query(value = """
    SELECT * FROM payment_tb 
    WHERE paid_at BETWEEN ?1 AND ?2
""", nativeQuery = true)
    List<Payment> findPaymentsBetweenDates(String startDate, String endDate);


}
