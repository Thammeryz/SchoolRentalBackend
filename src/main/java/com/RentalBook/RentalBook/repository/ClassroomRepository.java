package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.model.enums.ClassName;
import com.RentalBook.RentalBook.model.enums.Stream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {

        @Query(value = "SELECT * FROM classroom_tb", nativeQuery = true)
        List<Classroom> findAllClassroom();

        @Query(value = "SELECT * FROM student_tb s WHERE s.classroom_id = ?1", nativeQuery = true)
        List<Student> getAllStudentsFromClassroom(Long roomID);

        @Query(value = "SELECT r.* FROM rental_tb r JOIN student_tb s ON r.student_id = s.id WHERE s.classroom_id = ?1", nativeQuery = true)
        List<Rental> getAllBookRentalFromClassroom(Long roomID);

        @Query(value = "SELECT * FROM classroom_tb c WHERE c.school_id = ?1", nativeQuery = true)
        List<Classroom> findBySchoolId(Long schoolId);

        @Query(value = "SELECT * FROM classroom_tb c WHERE c.classroom_id = ?1", nativeQuery = true)
        List<Classroom> findByTeacherId(Long teacherId);

        @Query(value = "SELECT * FROM classroom_tb WHERE class_name = ?1", nativeQuery = true)
        List<Classroom> getClassroomsByClassName(String className);

        @Query(value = "SELECT * FROM classroom_tb WHERE class_name = ?1 AND stream = ?2", nativeQuery = true)
        Optional<Classroom> getClassroomsByClassNameAndStream(String className, String stream);

        @Query(value = "SELECT COUNT(*) > 0 FROM classroom_tb WHERE class_name = ?1 AND stream = ?2", nativeQuery = true)
        boolean existsByClassNameAndStream(String className, String stream);


        @Query(
                value = "SELECT COUNT(*) > 0 FROM classroom_tb " +
                        "WHERE class_name = ?1 AND stream = ?2 AND school_id = ?3", nativeQuery = true)
        boolean existsByClassNameAndStreamAndSchoolId(String className, String stream, Long schoolId);

}

