package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Book;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.enums.BookCondition;
import com.RentalBook.RentalBook.repository.*;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Data
public class RentalService {

    private final RentalRepository rentalRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    private final ClassroomRepository classroomRepository;
    private final SchoolRepository schoolRepository;
    private final TeacherRepository teacherRepository;
    private final BookAllocationRepository bookAllocationRepository;

    public RentalService(RentalRepository rentalRepository,
                         StudentRepository studentRepository,
                         BookRepository bookRepository,
                         ClassroomRepository classroomRepository,
                         SchoolRepository schoolRepository,
                         TeacherRepository teacherRepository,
                         BookAllocationRepository bookAllocationRepository) {
        this.rentalRepository = rentalRepository;
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
        this.classroomRepository = classroomRepository;
        this.schoolRepository = schoolRepository;
        this.teacherRepository = teacherRepository;
        this.bookAllocationRepository = bookAllocationRepository;
    }
    // Get total penalty amount for a school
    public Double getTotalPenaltyBySchool(Long schoolId) {
        return rentalRepository.getTotalPenaltyBySchool(schoolId);
    }

    // Get rental history for a specific book (all rentals ordered by issue date desc)
    public List<Rental> getRentalHistoryForBook(Long bookId) {
        return rentalRepository.getRentalHistoryForBook(bookId);
    }

    // Get active (not returned) rentals for a book
    public List<Rental> findActiveRentalsByBookId(Long bookId) {
        return rentalRepository.findActiveRentalsByBookId(bookId);
    }

    // Get rentals by book condition (e.g. LOST, DAMAGED, GOOD)
    public List<Rental> getAllStudentsWithStatus(String bookCondition) {
        return rentalRepository.getAllStudentsWithStatus(bookCondition);
    }

    // Get rentals with unpaid penalties (amount > 0)
    public List<Rental> getAllStudentsWithPenaltyGreaterThanZero() {
        return rentalRepository.getAllStudentsWithPenaltyGreaterThanZero();
    }


    // Check if student is eligible to rent
    public boolean canStudentRent(Long studentId) {
        List<Rental> unpaidLost = rentalRepository.findUnpaidLostBooks(studentId);
        return unpaidLost.isEmpty();
    }

    // Rent a book to a student
public Rental rentBook(Long studentId, Long bookId, Long teacherId) {
    if (!canStudentRent(studentId)) {
        throw new IllegalStateException("Student has unpaid lost book penalties.");
    }

    Student student = studentRepository.findById(studentId)
            .orElseThrow(() -> new IllegalArgumentException("Student not found"));

    Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new IllegalArgumentException("Book not found"));

    // Add this to fetch and set the teacher
    Teacher teacher = teacherRepository.findById(teacherId)
            .orElseThrow(() -> new IllegalArgumentException("Teacher not found"));

    if (book.getAvailableQuantity() <= 0) {
        throw new IllegalStateException("Book is not available.");
    }

    Rental rental = new Rental();
    rental.setBook(book);
    rental.setStudent(student);
    rental.setTeacher(teacher);  // Set the teacher here
    rental.setIssuedAt(LocalDateTime.now());
    rental.setDueDate(LocalDate.now().plusYears(1));
    rental.setReturned(false);
    rental.setBookCondition(BookCondition.GOOD);
    rental.setPenalty(0.0);
    rental.setPenaltyPaid(true);
    rental.setPenaltyReason(null);

    // reduce quantity
    book.setAvailableQuantity(book.getAvailableQuantity() - 1);
    bookRepository.save(book);

    return rentalRepository.save(rental);
}

    // Return a book
    public Rental returnBook(Long rentalId, BookCondition bookCondition, boolean lostOrDamaged, double penaltyAmount, String penaltyReason) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found"));

        rental.setReturned(true);
        rental.setReturnedAt(LocalDateTime.now());
        rental.setBookCondition(bookCondition);

        if (lostOrDamaged) {
            rental.setPenalty(penaltyAmount);
            rental.setPenaltyPaid(false);
            rental.setPenaltyReason(penaltyReason);
        }

        // increase book quantity if not lost
        if (bookCondition != BookCondition.LOST) {
            Book book = rental.getBook();
            book.setAvailableQuantity(book.getAvailableQuantity() + 1);
            bookRepository.save(book);
        }

        return rentalRepository.save(rental);
    }

    // Pay penalty for lost/damaged book
    public Rental payPenalty(Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found"));

        rental.setPenaltyPaid(true);
        return rentalRepository.save(rental);
    }

    // Get rental history for a student
    public List<Rental> getStudentRentalHistory(Long studentId) {
        return rentalRepository.getStudentWithBooksByStudentId(studentId);
    }

    // Get all books rented from a classroom
    public List<Rental> getRentalsByClassroom(Long classroomId) {
        return rentalRepository.getAllBookRentalFromClassroom(classroomId);
    }

    // Get all penalties by class
    public double getTotalPenaltyByClassroom(Long classroomId) {
        return rentalRepository.getTotalPenaltyByClassroom(classroomId);
    }

    // Get all books a headmaster has allocated to teachers
    public List<Book> getBooksAllocatedByHeadmaster(Long headmasterId) {
        return bookRepository.findAllBooksFromHeadmasterToTeacher(headmasterId);
    }

    public Map<String, List<Rental>> getTeacherRentals(Long teacherId) {
        Map<String, List<Rental>> result = new HashMap<>();
        result.put("active", rentalRepository.findActiveRentalsByTeacherId(teacherId));
        result.put("returned", rentalRepository.findReturnedRentalsByTeacherId(teacherId));
        return result;
    }

    public Rental getRentalById(Long id) {
        return rentalRepository.findById(id).orElse(null);
    }

    public Rental saveRental(Rental rental) {
        return rentalRepository.save(rental);
    }

    // Get active rentals by student
    public List<Rental> getActiveRentalsByStudent(Long studentId) {
        return rentalRepository.findRentalsByStudentId(studentId);
    }
    // Delete rental by ID
    public void deleteRental(Long rentalId) {
        if (!rentalRepository.existsById(rentalId)) {
            throw new IllegalArgumentException("Rental not found");
        }
        rentalRepository.deleteById(rentalId);
    }


    public List<Rental> getRentalsByDateRange(LocalDate startDate, LocalDate endDate) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(LocalTime.MAX);
        return rentalRepository.findRentalsByDateRange(startDateTime, endDateTime);
    }

    public List<Rental> getAllLostBooks() {
        return rentalRepository.findAllLostBooks();
    }

    public List<Rental> getAllDamagedBooks() {
        return rentalRepository.findAllDamagedBooks();
    }

    public List<Rental> getOverdueRentals() {
        return rentalRepository.findOverdueRentals();
    }

    public Long getTotalRentalsByTeacher(Long teacherId) {
        return rentalRepository.findTotalRentalByTeacher(teacherId);
    }

}