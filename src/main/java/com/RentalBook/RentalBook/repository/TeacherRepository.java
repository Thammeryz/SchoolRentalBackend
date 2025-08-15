package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository< Teacher,Long > {

    @Query(value = "SELECT t.* FROM teacher_tb t JOIN school_tb s ON t.school_id = s.id WHERE t.user_id = ?1", nativeQuery = true)
    Optional<Teacher> getTeacherBySchool(Long userId);

    @Query(value = "SELECT t.* FROM teacher_tb t JOIN users_tb u ON t.user_id = u.user_id WHERE u.user_id = ?1", nativeQuery = true)
    Optional<Teacher> getTeacher(Long userId);
//    SELECT * FROM teacher_tb t JOIN users_tb u ON t.user_id = u.user_id WHERE u.user_id =


    @Query(value = "SELECT t.* FROM teacher_tb t WHERE t.school_id = ?1", nativeQuery = true)
    List<Teacher> findBySchoolId(Long schoolId);

    @Query(value = "SELECT t.* FROM teacher_tb t WHERE t.class_id = ?1", nativeQuery = true)
    List<Teacher> findByClassroomId(Long classroomId);


}
