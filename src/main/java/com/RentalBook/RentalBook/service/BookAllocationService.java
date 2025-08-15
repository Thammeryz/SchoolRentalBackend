package com.RentalBook.RentalBook.service;
import com.RentalBook.RentalBook.model.Book;
import com.RentalBook.RentalBook.model.BookAllocation;
import com.RentalBook.RentalBook.model.Headmaster;
import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.repository.BookAllocationRepository;
import com.RentalBook.RentalBook.repository.BookRepository;
import com.RentalBook.RentalBook.repository.HeadmasterRepository;
import com.RentalBook.RentalBook.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Data
public class BookAllocationService {

    @Autowired
    private BookAllocationRepository bookAllocationRepository;
    private final TeacherRepository teacherRepository;
    private final HeadmasterRepository headmasterRepository;
    private final BookRepository bookRepository;

    public List<BookAllocation> getAllAllocations() {
        return bookAllocationRepository.findAllAllocations();
    }

    public List<BookAllocation> findByTeacherId(Long teacherId) {
        return bookAllocationRepository.findByTeacherId(teacherId);
    }

    public List<BookAllocation> findByHeadmasterId(Long headmasterId) {
        return bookAllocationRepository.findByHeadmasterId(headmasterId);
    }

    public List<BookAllocation> findByBookId(Long bookId) {
        return bookAllocationRepository.findByBookId(bookId);
    }

    public List<BookAllocation> findBySchoolId(Long schoolId) {
        return bookAllocationRepository.findBySchoolId(schoolId);
    }

    public List<BookAllocation> findActiveAllocationsByTeacherId(Long teacherId) {
        return bookAllocationRepository.findActiveAllocationsByTeacherId(teacherId);
    }

@Transactional
public BookAllocation allocateBook(Long headmasterId, Long teacherId, Long bookId, int quantity) {
    // Validate inputs
    if (quantity <= 0) {
        throw new IllegalArgumentException("Quantity must be positive");
    }

    Headmaster headmaster = headmasterRepository.getHeadmaster(headmasterId)
            .orElseThrow(() -> new RuntimeException("Headmaster not found"));

    Teacher teacher = teacherRepository.getTeacher(teacherId)
            .orElseThrow(() -> new RuntimeException("Teacher not found"));

    Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new RuntimeException("Book not found"));

    // Check available quantity
    if (book.getAvailableQuantity() < quantity) {
        throw new RuntimeException("Not enough books available");
    }

    // Update book quantity
    book.setAvailableQuantity(book.getAvailableQuantity() - quantity);
    bookRepository.save(book);

    // Create allocation
    BookAllocation allocation = new BookAllocation();
    allocation.setHeadmaster(headmaster);
    allocation.setTeacher(teacher);
    allocation.setBook(book);
    allocation.setQuantityAllocated(quantity);
    allocation.setAllocationDate(LocalDate.now());

    return bookAllocationRepository.save(allocation);
}


    public void delete(Long id) {
        bookAllocationRepository.deleteById(id);
    }
    // Find allocation by ID (optional)

    public Optional<BookAllocation> findById(Long id) {
        return bookAllocationRepository.findById(id);
    }
}
