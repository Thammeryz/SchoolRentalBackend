
package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

//    @Query(value = "SELECT * FROM rental_tb r WHERE r.teacher_id = ?1 AND r.returned_at IS NULL", nativeQuery = true)
//    List<Rental> findRentalsByTeacherId(Long teacherId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.teacher_id = ?1 AND r.returned_at IS NULL", nativeQuery = true)
    List<Rental> findActiveRentalsByTeacherId(Long teacherId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.teacher_id = ?1 AND r.returned_at IS NOT NULL", nativeQuery = true)
    List<Rental> findReturnedRentalsByTeacherId(Long teacherId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.student_id = ?1 AND r.returned_at IS NULL", nativeQuery = true)
    List<Rental> findRentalsByStudentId(Long studentId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.student_id = ?1", nativeQuery = true)
    List<Rental> getStudentWithBooksByStudentId(Long studentId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.book_condition = ?1", nativeQuery = true)
    List<Rental> getAllStudentsWithStatus(String bookCondition);



    @Query(value = "SELECT * FROM rental_tb WHERE penalty > 0 AND penalty_paid = false", nativeQuery = true)
    List<Rental> getAllStudentsWithPenaltyGreaterThanZero();

    @Query(value = "SELECT r.* FROM rental_tb r JOIN student_tb s ON r.student_id = s.id WHERE s.classroom_id = ?1", nativeQuery = true)
    List<Rental> getAllBookRentalFromClassroom(Long classroomId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.book_id = ?1 AND r.returned_at IS NULL", nativeQuery = true)
    List<Rental> findActiveRentalsByBookId(Long bookId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.student_id = ?1 AND r.book_condition = 'LOST' AND r.penalty_paid = false", nativeQuery = true)
    List<Rental> findUnpaidLostBooks(Long studentId);

    @Query(value = "SELECT SUM(p.amount) FROM penalty_tb p JOIN rental_tb r ON r.id = p.rental_id JOIN student_tb s ON s.id = r.student_id WHERE s.classroom_id = ?1", nativeQuery = true)
    Double getTotalPenaltyByClassroom(Long classId);

    @Query(value = "SELECT SUM(p.amount) FROM penalty_tb p JOIN rental_tb r ON r.id = p.rental_id JOIN student_tb s ON s.id = r.student_id WHERE s.school_id = ?1", nativeQuery = true)
    Double getTotalPenaltyBySchool(Long schoolId);

    @Query(value = "SELECT * FROM rental_tb WHERE book_id = ?1 ORDER BY issue_date DESC", nativeQuery = true)
    List<Rental> getRentalHistoryForBook(Long bookId);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.student_id = ?1 AND r.penalty_paid = false", nativeQuery = true)
    List<Rental> findByStudentStdIdAndPenaltyPaidFalse(Long studentId);

//    @Query("SELECT r FROM Rental r " + "WHERE r.returned = false " + "AND r.dueDate < CURRENT_DATE " + "ORDER BY r.dueDate ASC")
//    List<Rental> findOverdueRentals();

    // Find rentals by date range
//    @Query(value = "SELECT * FROM rental_tb r WHERE r.issued_at BETWEEN ?1 AND ?2", nativeQuery = true)
//    List<Rental> findRentalsByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT r FROM Rental r WHERE r.issuedAt BETWEEN ?1 AND ?2")
    List<Rental> findRentalsByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    @Query(value = "SELECT * FROM rental_tb r WHERE r.book_condition = 'LOST'", nativeQuery = true)
    List<Rental> findAllLostBooks();

    @Query(value = "SELECT * FROM rental_tb r WHERE r.book_condition = 'DAMAGED'", nativeQuery = true)
    List<Rental> findAllDamagedBooks();

    // Find overdue rentals (alternative implementation)
    @Query(value = "SELECT * FROM rental_tb r WHERE r.returned_at IS NULL AND r.due_date < CURRENT_DATE", nativeQuery = true)
    List<Rental> findOverdueRentals();

    // Total rentals (both active and returned)
    @Query(value = "SELECT COUNT(*) FROM rental_tb r WHERE r.teacher_id = ?1", nativeQuery = true)
    Long findTotalRentalByTeacher(Long teacherId);
}
