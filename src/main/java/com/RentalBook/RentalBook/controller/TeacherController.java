package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    // Create or save teacher (usually user info)
    @PostMapping
    public ResponseEntity<?> createTeacher(@RequestBody User user) {
        User savedUser = teacherService.saveTeacher(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // Get all teachers (returns users with teacher role)
    @GetMapping
    public ResponseEntity<List<User>> getAllTeachers() {
        List<User> teachers = teacherService.getAllTeachers();
        return ResponseEntity.ok(teachers);
    }

    // Get teacher by userId
    @GetMapping("/{userId}")
    public ResponseEntity<?> getTeacherByUserId(@PathVariable Long userId) {
        Optional<Teacher> teacherOpt = teacherService.getTeacher(userId);
        if (teacherOpt.isPresent()) {
            return ResponseEntity.ok(teacherOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Teacher not found"));
        }
    }

    // Update teacher info (via User)
    @PutMapping("/{userId}")
    public ResponseEntity<?> updateTeacher(@PathVariable Long userId, @RequestBody User updatedUser) {
        Optional<Teacher> teacherOpt = teacherService.getTeacher(userId);
        if (teacherOpt.isPresent()) {
            Teacher existingTeacher = teacherOpt.get();
            User user = existingTeacher.getUser();

            // Update allowed User fields
            user.setFirstName(updatedUser.getFirstName());
            user.setLastName(updatedUser.getLastName());
            user.setUsername(updatedUser.getUsername());
            user.setEmail(updatedUser.getEmail());
            user.setPhoneNumber(updatedUser.getPhoneNumber());
            user.setAddress(updatedUser.getAddress());
            user.setGender(updatedUser.getGender());
            user.setRole(updatedUser.getRole());
            // Handle password update carefully (hashing etc)
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                // You need to inject PasswordEncoder in service/controller for this
                // Example: user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
                user.setPassword(updatedUser.getPassword()); // Replace with encoded password in real app
            }

            User savedUser = teacherService.saveTeacher(user);
            return ResponseEntity.ok(savedUser);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Teacher not found"));
        }
    }

    // Delete teacher by user id
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Long userId) {
        teacherService.deleteTeacher(userId);
        return ResponseEntity.ok(Map.of("message", "Teacher deleted"));
    }

    // Get teachers by school id
    @GetMapping("/school/{schoolId}")
    public ResponseEntity<List<Teacher>> getTeachersBySchool(@PathVariable Long schoolId) {
        List<Teacher> teachers = teacherService.findBySchoolId(schoolId);
        return ResponseEntity.ok(teachers);
    }

    // Get teachers by classroom id
    @GetMapping("/classroom/{classroomId}")
    public ResponseEntity<List<Teacher>> getTeachersByClassroom(@PathVariable Long classroomId) {
        List<Teacher> teachers = teacherService.findByClassroomId(classroomId);
        return ResponseEntity.ok(teachers);
    }
}
