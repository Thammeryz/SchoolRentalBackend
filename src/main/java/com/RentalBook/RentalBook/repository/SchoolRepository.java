package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {

    @Query(value = "SELECT * FROM school_tb s WHERE s.code = ?1", nativeQuery = true)
    Optional<School> findByCode(String code);

    @Query(value = "SELECT s.* FROM school_tb s JOIN users_tb u ON s.user_id = u.user_id WHERE u.user_id = ?1 AND u.role = 'HEADMASTER'", nativeQuery = true)
    Optional<School> findByHeadmaster(Long headmasterId);

    @Query(value = "SELECT * FROM school_tb s WHERE s.is_active = true", nativeQuery = true)
    List<School> findAllActiveSchools();

    // Get all schools
    @Query(value = "SELECT * FROM school_tb", nativeQuery = true)
    List<School> findAllSchools();

    // Get school by ID
    @Query(value = "SELECT * FROM school_tb WHERE school_id = ?1", nativeQuery = true)
    Optional<School> findSchoolById(Long id);

    // Get all classrooms for a specific school
    @Query(value = "SELECT * FROM classroom_tb WHERE school_id = ?1", nativeQuery = true)
    List<Classroom> findClassroomsBySchoolId(Long schoolId);

    // Check if school exists by code
    @Query(value = "SELECT CASE WHEN COUNT(*) > 0 THEN true ELSE false END FROM school_tb WHERE code = ?1", nativeQuery = true)
    boolean existsByCode(String code);



//    @Query(value = "SELECT COUNT(*) FROM classroom_tb", nativeQuery = true)
//    int getTotalNumberOfClassrooms();
//
//    @Query(value = "SELECT COUNT(*) FROM users_tb WHERE role = 'TEACHER'", nativeQuery = true)
//    int getTotalNumberOfTeachers();
//
//    @Query(value = "SELECT COUNT(*) FROM student_tb", nativeQuery = true)
//    int getTotalNumberOfStudents();
//
//    @Query(value = "SELECT COUNT(*) FROM book_tb", nativeQuery = true)
//    int getTotalNumberOfBooks();
//
//    @Query(value = "SELECT COUNT(*) FROM users_tb WHERE role = 'HEADMASTER'", nativeQuery = true)
//    int getTotalNumberOfHeadmasters();

}
