package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.BookAllocation;
import com.RentalBook.RentalBook.service.BookAllocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book-allocations")
@RequiredArgsConstructor
public class BookAllocationController {

    private final BookAllocationService bookAllocationService;


    @GetMapping
    public ResponseEntity<List<BookAllocation>> getAllAllocations() {
        return ResponseEntity.ok(bookAllocationService.getAllAllocations());
    }

    @GetMapping("/teacher/{teacherId}")
    public List<BookAllocation> getByTeacherId(@PathVariable Long teacherId) {
        return bookAllocationService.findByTeacherId(teacherId);
    }

    @GetMapping("/headmaster/{headmasterId}")
    public List<BookAllocation> getByHeadmasterId(@PathVariable Long headmasterId) {
        return bookAllocationService.findByHeadmasterId(headmasterId);
    }

    @GetMapping("/book/{bookId}")
    public List<BookAllocation> getByBookId(@PathVariable Long bookId) {
        return bookAllocationService.findByBookId(bookId);
    }
//
//    @GetMapping("/school/{schoolId}")
//    public List<BookAllocation> getBySchoolId(@PathVariable Long schoolId) {
//        return bookAllocationService.findBySchoolId(schoolId);
//    }
    @PostMapping
    public BookAllocation allocateBook(@RequestParam Long headmasterId,
                                       @RequestParam Long teacherId,
                                       @RequestParam Long bookId,
                                       @RequestParam int quantity) {
        return bookAllocationService.allocateBook(headmasterId, teacherId, bookId, quantity);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookAllocationService.delete(id);
    }

    // Find allocations by school id
    @GetMapping("/school/{schoolId}")
    public ResponseEntity<List<BookAllocation>> findBySchoolId(@PathVariable Long schoolId) {
        List<BookAllocation> list = bookAllocationService.findBySchoolId(schoolId);
        return ResponseEntity.ok(list);
    }

}
