package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Book;
import com.RentalBook.RentalBook.repository.BookRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Data
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> searchByTitle(String title) {
        return bookRepository.searchByTitle(title);
    }
    // BookService.java
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Book> findBookByAuthor(String author) {
        return bookRepository.findBookByAuthor(author);
    }

//    public List<Book> findBookBySchool(Long schoolId) {
//        return bookRepository.findBookBySchoolId(schoolId);
//    }
//
//    public List<Book> findBookByClassroom(Long classroomId) {
//        return bookRepository.findBookByClassroom(classroomId);
//    }

//    public List<Book> findAllBooksFromHeadmasterToTeacher(Long headmasterId) {
//        return bookRepository.findAllBooksFromHeadmasterToTeacher(headmasterId);
//    }

    public List<Book> findAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }

    public Optional<Book> findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }
    public Integer getTotalBook() {
        return bookRepository.getTotalBook();
    }

    public Book save(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }


}
