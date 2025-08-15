package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;



    // Create new student
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student saved = studentService.saveStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);

    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> list = studentService.getAllStudents();
        return ResponseEntity.ok(list);
    }

    // Get student by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentService.findStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        return studentService.findStudentById(id)
                .map(existing -> {
                    existing.setFullName(updated.getFullName());
                    existing.setAddress(updated.getAddress());
                    existing.setDateOfBirth(updated.getDateOfBirth());
                    existing.setGender(updated.getGender());
                    existing.setStudentCode(updated.getStudentCode());
                    existing.setClassroom(updated.getClassroom());
                    existing.setActive(updated.isActive());
                    Student saved = studentService.saveStudent(existing);
                    return ResponseEntity.ok(saved);
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    // Search students by name (query param)
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudentsByName(@RequestParam String fullName) {
        List<Student> list = studentService.searchByName(fullName);
        return ResponseEntity.ok(list);
    }

    // Get all students by classroom
    @GetMapping("/classroom/{classroomId}")
    public ResponseEntity<List<Student>> getStudentsByClassroom(@PathVariable Long classroomId) {
        List<Student> list = studentService.getAllStudentsByClassroom(classroomId);
        return ResponseEntity.ok(list);
    }


    // Get students by classroom name
    @GetMapping("/classroom/name/{className}")
    public ResponseEntity<List<Student>> getStudentsByClassName(@PathVariable String className) {
        List<Student> list = studentService.findStudentsByClassName(className);
        return ResponseEntity.ok(list);
    }

    // Get students by classroom name and stream
    @GetMapping("/classroom/name/{className}/stream/{stream}")
    public ResponseEntity<List<Student>> getStudentsByClassNameAndStream(@PathVariable String className, @PathVariable String stream) {
        List<Student> list = studentService.findStudentsByClassNameAndStream(className, stream);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{student_id}/status")
    public ResponseEntity<Boolean> getStudentStatus(@PathVariable("student_id") Long studentId) {
        try {
            boolean status = studentService.getStudentStatus(studentId);
            return ResponseEntity.ok(status);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{student_id}/status")
    public ResponseEntity<Void> updateStudentStatus(
            @PathVariable("student_id") Long studentId,
            @RequestParam boolean isActive,
            @RequestParam(required = false) String disableReason) {
        try {
            studentService.updateStudentStatus(studentId, isActive, disableReason);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
