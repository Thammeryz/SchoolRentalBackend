package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Book;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query(value = "SELECT * FROM book_tb b WHERE b.title LIKE %?1%", nativeQuery = true)
    List<Book> searchByTitle(String title);

    @Query(value = "SELECT * FROM book_tb b WHERE b.author LIKE %?1%", nativeQuery = true)
    List<Book> findBookByAuthor(String author);

//    @Query(value = "SELECT * FROM book_tb b WHERE b.school_id = ?1", nativeQuery = true)
//    List<Book> findBookBySchoolId(Long schoolId);
//
//    @Query(value = "SELECT * FROM book_tb b WHERE b.classroom_id = ?1", nativeQuery = true)
//    List<Book> findBookByClassroom(Long classroomId);

    @Query(value = "SELECT b.* FROM book_tb b JOIN book_allocation_tb ba ON ba.book_id = b.id WHERE ba.headmaster_id = ?1", nativeQuery = true)
    List<Book> findAllBooksFromHeadmasterToTeacher(Long headmasterId);

    @Query(value = "SELECT * FROM book_tb b WHERE b.available_quantity > 0", nativeQuery = true)
    List<Book> findAvailableBooks();

    @Query(value = "SELECT COUNT(*) FROM book_tb", nativeQuery = true)
    Integer getTotalBook();

    @Query(value = "SELECT * FROM book_tb b WHERE b.isbn = ?1", nativeQuery = true)
    Optional<Book> findByIsbn(String isbn);


//
//    @Query(value = "SELECT * FROM book_tb b WHERE b.book_id = ?1", nativeQuery = true)
//    Optional<Book> findByBookId(Long bookId);
}