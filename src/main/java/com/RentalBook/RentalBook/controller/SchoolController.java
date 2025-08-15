//package com.RentalBook.RentalBook.controller;
//
//import com.RentalBook.RentalBook.model.School;
//import com.RentalBook.RentalBook.service.SchoolService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/schools")
//@RequiredArgsConstructor
//public class SchoolController {
//
//    private final SchoolService schoolService;
//
//    @GetMapping
//    public List<School> getAllSchools() {
//        return schoolService.getAllSchools();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<School> getById(@PathVariable Long id) {
//        return schoolService.getSchoolById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public School save(@RequestBody School school) {
//        return schoolService.save(school);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        schoolService.deleteSchool(id);
//    }
//}
package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.School;
import com.RentalBook.RentalBook.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    // Create new school
    @PostMapping
    public ResponseEntity<?> createSchool(@RequestBody School school) {
        School saved = schoolService.save(school);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all schools
    @GetMapping
    public ResponseEntity<List<School>> getAllSchools() {
        List<School> list = schoolService.getAllSchools();
        return ResponseEntity.ok(list);
    }

    // Get school by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getSchoolById(@PathVariable Long id) {
        Optional<School> schoolOpt = schoolService.getSchoolById(id);
        if (schoolOpt.isPresent()) {
            return ResponseEntity.ok(schoolOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "School not found"));
        }
    }

    // Update school
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSchool(@PathVariable Long id, @RequestBody School updated) {
        Optional<School> schoolOpt = schoolService.getSchoolById(id);
        if (schoolOpt.isPresent()) {
            School existing = schoolOpt.get();
            existing.setName(updated.getName());
            existing.setCode(updated.getCode());
            //existing.setActive(updated.isActive());
            //existing.setAddress(updated.getAddress());
            // Update other allowed fields as needed
            School saved = schoolService.save(existing);
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "School not found"));
        }
    }

    // Delete school
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSchool(@PathVariable Long id) {
        schoolService.deleteSchool(id);
        return ResponseEntity.ok(Map.of("message", "School deleted"));
    }

    // Get classrooms by school id
    @GetMapping("/{id}/classrooms")
    public ResponseEntity<?> getClassroomsBySchool(@PathVariable Long id) {
        Optional<School> schoolOpt = schoolService.getSchoolById(id);
        if (schoolOpt.isPresent()) {
            List<Classroom> classrooms = schoolService.getClassroomsBySchoolId(id);
            return ResponseEntity.ok(classrooms);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "School not found"));
        }
    }

    // Check if school code exists
    @GetMapping("/exists/{code}")
    public ResponseEntity<?> schoolCodeExists(@PathVariable String code) {
        boolean exists = schoolService.schoolExistsByCode(code);
        return ResponseEntity.ok(Map.of("exists", exists));
    }
}
