//package com.RentalBook.RentalBook.repository;
//
//import com.RentalBook.RentalBook.model.Student;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//
//@Repository
//public interface StudentRepository extends JpaRepository<Student, Long> {
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.full_name LIKE %?1%", nativeQuery = true)
//    List<Student> searchByName(String fullName);
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.std_id = ?1", nativeQuery = true)
//    Optional<Student> findStudentById(Long id);
//
//    @Query(value = "SELECT s.* FROM student_tb s JOIN classroom_tb c ON s.class_id = c.class_id WHERE c.class_id = ?1", nativeQuery = true)
//    List<Student> getAllStudentsByClassroom(Long classroomId);
//
////
////    @Query(value = "SELECT * FROM student_tb WHERE std_id = ?1", nativeQuery = true)
////    List<Student> getAllStudent(Long id);
////
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.school_id = ?1", nativeQuery = true)
//    List<Student> getAllStudentsBySchool(Long schoolId);
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.std_id = ?1", nativeQuery = true)
//    List<Student> findAll();
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.student_code = ?1", nativeQuery = true)
//    Optional<Student> findStudentByCode(String studentCode);
//
//    @Query(value = "SELECT * FROM student_tb s WHERE s.class_id = ?1 AND s.is_active = true", nativeQuery = true)
//    List<Student> findActiveStudentsByClassroomId(Long classroomId);
//
//
//
//}

package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(value = "SELECT * FROM student_tb s WHERE s.full_name LIKE %?1%", nativeQuery = true)
    List<Student> searchByName(String fullName);

    @Query(value = "SELECT * FROM student_tb s WHERE s.std_id = ?1", nativeQuery = true)
    Optional<Student> findStudentById(Long id);

    @Query(value = "SELECT s.* FROM student_tb s JOIN classroom_tb c ON s.classroom_id = c.classroom_id WHERE c.classroom_id = ?1", nativeQuery = true)
    List<Student> getAllStudentsByClassroom(Long classroomId);

//    @Query(value = "SELECT * FROM student_tb s WHERE s.school_id = ?1", nativeQuery = true)
//    List<Student> getAllStudentsBySchool(Long schoolId);

    @Query(value = "SELECT * FROM student_tb s WHERE s.student_code = ?1", nativeQuery = true)
    Optional<Student> findStudentByCode(String studentCode);

    @Query(value = "SELECT * FROM student_tb s WHERE s.classroom_id = ?1 AND s.is_active = true", nativeQuery = true)
    List<Student> findActiveStudentsByClassroomId(Long classroomId);

    @Query(value = "SELECT s.* FROM student_tb s JOIN classroom_tb c ON s.classroom_id = c.class_id WHERE c.class_name = ?1", nativeQuery = true)
    List<Student> findStudentsByClassName(String className);

    @Query(value = "SELECT s.* FROM student_tb s JOIN classroom_tb c ON s.classroom_id = c.classroom_id WHERE c.class_name = ?1 AND c.stream = ?2", nativeQuery = true)
    List<Student> findStudentsByClassNameAndStream(String className, String stream);

    @Query(value = "SELECT * FROM student_tb WHERE classroom_id = ?1", nativeQuery = true)
    List<Student> findByClassroomId(Long classroomId);

    @Query(value = "SELECT * FROM student_tb WHERE is_active = true", nativeQuery = true)
    List<Student> findActiveStudents();

    @Query(value = "SELECT COUNT(*) > 0 FROM student_tb WHERE student_code = ?1", nativeQuery = true)
    boolean existsByStudentCode(String studentCode);
}
