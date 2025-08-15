package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.model.Headmaster;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.service.HeadmasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/api/headmasters")
@RequiredArgsConstructor
public class HeadmasterController {

    private final HeadmasterService headmasterService;

    @PostMapping
    public ResponseEntity<?> createHeadmaster(@RequestBody Headmaster headmaster) {
        Headmaster saved = headmasterService.save(headmaster);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllHeadmasters() {
        List<User> headmasters = headmasterService.getAllHeadmasters();
        return ResponseEntity.ok(headmasters);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getHeadmasterByUserId(@PathVariable Long userId) {
        Optional<Headmaster> headmasterOpt = headmasterService.getHeadmaster(userId);
        if (headmasterOpt.isPresent()) {
            return ResponseEntity.ok(headmasterOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Headmaster not found"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateHeadmaster(@PathVariable Long id, @RequestBody Headmaster updated) {
        Optional<Headmaster> existingOpt = headmasterService.getHeadmaster(id);
        if (existingOpt.isPresent()) {
            Headmaster existing = existingOpt.get();
            existing.setSchool(updated.getSchool());
            existing.setUser(updated.getUser());
            Headmaster saved = headmasterService.save(existing);
            return ResponseEntity.ok(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Headmaster not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHeadmaster(@PathVariable Long id) {
        headmasterService.deleteHeadmaster(id);
        return ResponseEntity.ok(Map.of("message", "Headmaster deleted"));
    }

    @GetMapping("/{userId}/school")
    public ResponseEntity<?> getHeadmasterSchool(@PathVariable Long userId) {
        Optional<Headmaster> schoolOpt = headmasterService.getHeadmasterSchool(userId);
        if (schoolOpt.isPresent()) {
            return ResponseEntity.ok(schoolOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Headmaster’s school not found"));
        }
    }

    @GetMapping("/school/{schoolId}")
    public ResponseEntity<?> findBySchoolId(@PathVariable Long schoolId) {
        Optional<Headmaster> headmasterOpt = headmasterService.findBySchoolId(schoolId);
        if (headmasterOpt.isPresent()) {
            return ResponseEntity.ok(headmasterOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Headmaster for this school not found"));
        }
    }
}
