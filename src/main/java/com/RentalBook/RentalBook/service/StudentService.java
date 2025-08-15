
package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.repository.ClassroomRepository;
import com.RentalBook.RentalBook.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Data
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> findStudentById(Long id) {
        return studentRepository.findStudentById(id);
    }

    public Optional<Student> findStudentByCode(String studentCode) {
        return studentRepository.findStudentByCode(studentCode);
    }

    public List<Student> getAllStudentsByClassroom(Long classroomId) {
        return studentRepository.getAllStudentsByClassroom(classroomId);
    }

//    public List<Student> getAllStudentsBySchool(Long schoolId) {
//        return studentRepository.getAllStudentsBySchool(schoolId);
//    }

    public List<Student> findActiveStudentsByClassroomId(Long classroomId) {
        return studentRepository.findActiveStudentsByClassroomId(classroomId);
    }

    public List<Student> findStudentsByClassName(String className) {
        return studentRepository.findStudentsByClassName(className);
    }

    public List<Student> findStudentsByClassNameAndStream(String className, String stream) {
        return studentRepository.findStudentsByClassNameAndStream(className, stream);
    }

    @Transactional
    public Student createStudent(Student student, Long classroomId) {
        // Check if the classroom exists
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        student.setClassroom(classroom);
        return studentRepository.save(student);
    }

    @Transactional
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = studentRepository.findStudentById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setAddress(updatedStudent.getAddress());
        existingStudent.setDateOfBirth(updatedStudent.getDateOfBirth());
        existingStudent.setGender(updatedStudent.getGender());
        existingStudent.setParentName(updatedStudent.getParentName());
        existingStudent.setParentPhone(updatedStudent.getParentPhone());

        // Handle classroom update
        if (updatedStudent.getClassroom() != null) {
            Classroom classroom = classroomRepository.findById(updatedStudent.getClassroom().getId())
                    .orElseThrow(() -> new RuntimeException("Classroom not found"));
            existingStudent.setClassroom(classroom);
        }

        return studentRepository.save(existingStudent);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchByName(String fullName) {
        return studentRepository.searchByName(fullName);
    }

    @Transactional
    public void updateStudentStatus(Long studentId, boolean isActive, String disableReason) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        if (student.isActive() == isActive) {
            throw new RuntimeException("Student already has active status: " + isActive);
        }

        student.setActive(isActive);
        if (!isActive) {
            student.setDisableReason(disableReason);
        } else {
            student.setDisableReason(null); // Clear disable reason when activating
        }

        studentRepository.save(student);
    }

    public boolean getStudentStatus(Long studentId) {
        return studentRepository.findById(studentId)
                .map(Student::isActive)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
    }
}
