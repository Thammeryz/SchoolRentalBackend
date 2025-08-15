package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.BookAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookAllocationRepository extends JpaRepository<BookAllocation, Long> {

    @Query(value = "SELECT * FROM book_allocation_tb bd WHERE bd.teacher_id = ?1", nativeQuery = true)
    List<BookAllocation> findByTeacherId(Long teacherId);

    @Query(value = "SELECT * FROM book_allocation_tb bd WHERE bd.headmaster_id = ?1", nativeQuery = true)
    List<BookAllocation> findByHeadmasterId(Long headmasterId);

    @Query(value = "SELECT * FROM book_allocation_tb bd WHERE bd.book_id = ?1", nativeQuery = true)
    List<BookAllocation> findByBookId(Long bookId);

    @Query(value = "SELECT * FROM book_allocation_tb bd WHERE bd.school_id = ?1", nativeQuery = true)
    List<BookAllocation> findBySchoolId(Long schoolId);

    @Query(value = "SELECT * FROM book_allocation_tb bd WHERE bd.teacher_id = ?1 AND bd.quantity_remaining > 0", nativeQuery = true)
    List<BookAllocation> findActiveAllocationsByTeacherId(Long teacherId);

    @Query(value = "SELECT * FROM book_allocation_tb", nativeQuery = true)
    List<BookAllocation> findAllAllocations();


}