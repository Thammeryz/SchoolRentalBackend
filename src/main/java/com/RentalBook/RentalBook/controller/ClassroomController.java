
package com.RentalBook.RentalBook.controller;
import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.service.ClassroomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/classrooms")
@RequiredArgsConstructor
public class ClassroomController {

    private final ClassroomService classroomService;


    @PostMapping
    public ResponseEntity<Classroom> createClassroom(@RequestBody Classroom classroom) {
        Classroom savedClassroom = classroomService.saveClassroom(classroom);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClassroom);
    }



    // Get all classrooms
    @GetMapping
    public ResponseEntity<List<Classroom>> getAllClassrooms() {
        List<Classroom> list = classroomService.getAllClassrooms();
        return ResponseEntity.ok(list);
    }

    // Get classroom by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getClassroomById(@PathVariable Long id) {
        Optional<Classroom> classroomOpt = classroomService.getClassroomById(id);
        if (classroomOpt.isPresent()) {
            return ResponseEntity.ok(classroomOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Classroom not found"));
        }
    }

    // Update classroom
    @PutMapping("/{id}")
    public ResponseEntity<?> updateClassroom(@PathVariable Long id, @RequestBody Classroom updated) {
        Optional<Classroom> classroomOpt = classroomService.getClassroomById(id);
        if (classroomOpt.isPresent()) {
            Classroom existing = classroomOpt.get();
            existing.setClass_name(updated.getClass_name());
            existing.setStream(updated.getStream());
            // Add other updatable fields here
            Classroom saved = classroomService.saveClassroom(existing);
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Classroom not found"));
        }
    }

    // Delete classroom
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClassroom(@PathVariable Long id) {
        classroomService.deleteClassroom(id);
        return ResponseEntity.ok(Map.of("message", "Classroom deleted"));
    }

    // Get all students in a classroom
    @GetMapping("/{id}/students")
    public ResponseEntity<List<Student>> getStudentsInClassroom(@PathVariable Long id) {
        List<Student> students = classroomService.getAllStudentsInClassroom(id);
        return ResponseEntity.ok(students);
    }

    // Get all book rentals for a classroom
    @GetMapping("/{id}/rentals")
    public ResponseEntity<List<Rental>> getBookRentalsForClassroom(@PathVariable Long id) {
        List<Rental> rentals = classroomService.getAllBookRentalsForClassroom(id);
        return ResponseEntity.ok(rentals);
    }

    // Get classrooms by class name
    @GetMapping("/search")
    public ResponseEntity<List<Classroom>> getClassroomsByName(@RequestParam String className) {
        List<Classroom> list = classroomService.getClassroomsByClassName(className);
        return ResponseEntity.ok(list);
    }


}
