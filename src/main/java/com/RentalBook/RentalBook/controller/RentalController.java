package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.model.enums.BookCondition;
import com.RentalBook.RentalBook.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

//    @PostMapping("/batch-rent")
//    public ResponseEntity<?> batchRent(@RequestBody RentRequest request) {
//        List<Rental> rentals = rentalService.rentBooks(request);
//        return ResponseEntity.ok(rentals);
//    }

    @PostMapping("/rent")
    public ResponseEntity<Rental> rentBook(@RequestParam Long studentId,
                                           @RequestParam Long bookId,
                                           @RequestParam Long teacherId) {
        Rental rental = rentalService.rentBook(studentId, bookId, teacherId);
        return ResponseEntity.ok(rental);
    }

    @PutMapping("/return/{rentalId}")
    public ResponseEntity<Rental> returnBook(
            @PathVariable Long rentalId,
            @RequestParam BookCondition bookCondition,
            @RequestParam boolean lostOrDamaged,
            @RequestParam double penaltyAmount,
            @RequestParam(required = false) String penaltyReason) {  // Make it optional if needed

        Rental returnedRental = rentalService.returnBook(
                rentalId,
                bookCondition,
                lostOrDamaged,
                penaltyAmount,
                penaltyReason);
        return ResponseEntity.ok(returnedRental);
    }


    // Get total penalty amount for a school
    @GetMapping("/penalty/total/school/{schoolId}")
    public ResponseEntity<Double> getTotalPenaltyBySchool(@PathVariable Long schoolId) {
        Double totalPenalty = rentalService.getTotalPenaltyBySchool(schoolId);
        return ResponseEntity.ok(totalPenalty != null ? totalPenalty : 0.0);
    }

    // Get rental history for a book
    @GetMapping("/history/book/{bookId}")
    public ResponseEntity<List<Rental>> getRentalHistoryForBook(@PathVariable Long bookId) {
        List<Rental> rentals = rentalService.getRentalHistoryForBook(bookId);
        return ResponseEntity.ok(rentals);
    }

    // Get active rentals for a book
    @GetMapping("/active/book/{bookId}")
    public ResponseEntity<List<Rental>> findActiveRentalsByBookId(@PathVariable Long bookId) {
        List<Rental> rentals = rentalService.findActiveRentalsByBookId(bookId);
        return ResponseEntity.ok(rentals);
    }

    // Get rentals by book condition
    @GetMapping("/status/{condition}")
    public ResponseEntity<List<Rental>> getAllStudentsWithStatus(@PathVariable String condition) {
        List<Rental> rentals = rentalService.getAllStudentsWithStatus(condition);
        return ResponseEntity.ok(rentals);
    }

    // Get rentals with unpaid penalties
    @GetMapping("/penalties/unpaid")
    public ResponseEntity<List<Rental>> getAllStudentsWithPenaltyGreaterThanZero() {
        List<Rental> rentals = rentalService.getAllStudentsWithPenaltyGreaterThanZero();
        return ResponseEntity.ok(rentals);
    }

    @PostMapping("/pay-penalty")
    public ResponseEntity<Rental> payPenalty(@RequestParam Long rentalId) {
        Rental rental = rentalService.payPenalty(rentalId);
        return ResponseEntity.ok(rental);
    }


    @GetMapping("/student-history/{studentId}")
    public ResponseEntity<List<Rental>> getStudentRentalHistory(@PathVariable Long studentId) {
        return ResponseEntity.ok(rentalService.getStudentRentalHistory(studentId));
    }

    @GetMapping("/classroom/{classroomId}")
    public ResponseEntity<List<Rental>> getRentalsByClassroom(@PathVariable Long classroomId) {
        return ResponseEntity.ok(rentalService.getRentalsByClassroom(classroomId));
    }


    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<Map<String, List<Rental>>> getTeacherRentals(@PathVariable Long teacherId) {
        return ResponseEntity.ok(rentalService.getTeacherRentals(teacherId));
    }

    @GetMapping("/active/student/{studentId}")
    public ResponseEntity<List<Rental>> getActiveRentalsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(rentalService.getActiveRentalsByStudent(studentId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRental(@PathVariable Long id, @RequestBody Rental updatedRental) {
        Rental existingRental = rentalService.getRentalById(id);
        if (existingRental == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Rental not found"));
        }
        // Update allowed fields, example:
        existingRental.setReturnedAt(updatedRental.getReturnedAt());
        existingRental.setBookCondition(updatedRental.getBookCondition());
        existingRental.setPenalty(updatedRental.getPenalty());
        existingRental.setPenaltyPaid(updatedRental.isPenaltyPaid());
        // add more updates if needed

        Rental saved = rentalService.saveRental(existingRental);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/check-eligibility/{studentId}")
    public ResponseEntity<Boolean> checkIfStudentCanRent(@PathVariable Long studentId) {
        return ResponseEntity.ok(rentalService.canStudentRent(studentId));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRental(@PathVariable Long id) {
        try {
            rentalService.deleteRental(id);
            return ResponseEntity.ok().body("Rental deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/date-range")
    public ResponseEntity<List<Rental>> getRentalsByDateRange(
            @RequestParam @DateTimeFormat(pattern = "MM/dd/yyyy") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "MM/dd/yyyy") LocalDate endDate) {
        List<Rental> rentals = rentalService.getRentalsByDateRange(startDate, endDate);
        return ResponseEntity.ok(rentals);
    }


    @GetMapping("/lost-books")
    public ResponseEntity<List<Rental>> getAllLostBooks() {
        return ResponseEntity.ok(rentalService.getAllLostBooks());
    }

    @GetMapping("/damaged-books")
    public ResponseEntity<List<Rental>> getAllDamagedBooks() {
        return ResponseEntity.ok(rentalService.getAllDamagedBooks());
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<Rental>> getOverdueRentals() {
        return ResponseEntity.ok(rentalService.getOverdueRentals());
    }

    @GetMapping("/teacher/{teacherId}/total")
    public Long getTotalRentalsByTeacher(@PathVariable Long teacherId) {
        return rentalService.getTotalRentalsByTeacher(teacherId);
    }

}
