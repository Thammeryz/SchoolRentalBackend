
package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Book;
import com.RentalBook.RentalBook.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // Create new book
    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        Book saved = bookService.save(book);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> list = bookService.findAvailableBooks();
        return ResponseEntity.ok(list);
    }

    // Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        Optional<Book> bookOpt = bookService.findById(id); // Use findById method
        if (bookOpt.isPresent()) {
            return ResponseEntity.ok(bookOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Book not found"));
        }
    }



    // Update book
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book updated) {
        Optional<Book> bookOpt = bookService.findById(id);
        if (bookOpt.isPresent()) {
            Book existing = bookOpt.get();
            existing.setTitle(updated.getTitle());
            existing.setAuthor(updated.getAuthor());
            existing.setIsbn(updated.getIsbn());
            existing.setPublisher(updated.getPublisher());
            existing.setPublicationYear(updated.getPublicationYear());
            existing.setBook_category(updated.getBook_category());
            existing.setTotalQuantity(updated.getTotalQuantity());
            existing.setAvailableQuantity(updated.getAvailableQuantity());
            // createdAt and updatedAt should be handled automatically by your entity

            Book saved = bookService.save(existing);
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Book not found"));
        }
    }

    // Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(Map.of("message", "Book deleted"));
    }

    // Search books by title
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchBooksByTitle(@RequestParam String title) {
        List<Book> list = bookService.searchByTitle(title);
        return ResponseEntity.ok(list);
    }

    // Search books by author
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchBooksByAuthor(@RequestParam String author) {
        List<Book> list = bookService.findBookByAuthor(author);
        return ResponseEntity.ok(list);
    }
//
//    // Get books by school
//    @GetMapping("/school/{schoolId}")
//    public ResponseEntity<List<Book>> getBooksBySchool(@PathVariable Long schoolId) {
//        List<Book> list = bookService.findBookBySchool(schoolId);
//        return ResponseEntity.ok(list);
//    }
//
//    // Get books by classroom
//    @GetMapping("/classroom/{classroomId}")
//    public ResponseEntity<List<Book>> getBooksByClassroom(@PathVariable Long classroomId) {
//        List<Book> list = bookService.findBookByClassroom(classroomId);
//        return ResponseEntity.ok(list);
//    }
    @GetMapping("/count")
    public ResponseEntity<Integer> getTotalBook() {
        return ResponseEntity.ok(bookService.getTotalBook());
    }

    @GetMapping("/available")
    public ResponseEntity<List<Book>> findAvailableBooks() {
        return ResponseEntity.ok(bookService.findAvailableBooks());
    }

//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        bookService.deleteBook(id);
//    }
}
