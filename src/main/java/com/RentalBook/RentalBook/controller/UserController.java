package com.RentalBook.RentalBook.controller;

import com.RentalBook.RentalBook.dto.PasswordChangeRequest;
import com.RentalBook.RentalBook.dto.UserRequest;
import com.RentalBook.RentalBook.dto.UserResponse;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.model.enums.Role;
import com.RentalBook.RentalBook.model.enums.Status;
import com.RentalBook.RentalBook.service.UserService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final UserService userService;
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("/{user_id}/status")
    public ResponseEntity<?> updateUserStatus(
            @PathVariable("user_id") Long userId,
            @RequestParam Status status) {

        try {
            userService.updateUserStatus(userId, status);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{user_id}/status")
    public ResponseEntity<Status> getUserStatus(@PathVariable("user_id") Long userId) {
        try {
            Status status = userService.getUserStatus(userId);
            return ResponseEntity.ok(status);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody UserRequest request) {
//        if (request.getUsername() == null ||  request.getPassword() == null) {
//            return ResponseEntity
//                    .status(HttpStatus.BAD_REQUEST)
//                    .body(Map.of("error", "Missing one of: username, email, password"));
//        }
//
//        try {
//            UserResponse response = userService.login(request);
//
//            return ResponseEntity.ok(Map.of(
//                    "message", "Login successful",
//                    "userId", response.getUser_id(),
//                    "username", response.getUsername(),
//                    "email", response.getEmail(),
//                    "role", response.getRole(),
//                    "status", response.getStatus()
//            ));
//
//        } catch (RuntimeException e) {
//            return ResponseEntity
//                    .status(HttpStatus.UNAUTHORIZED)
//                    .body(Map.of("error", e.getMessage()));
//        }
//    }
@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody UserRequest request) {
    if (request.getUsername() == null || request.getPassword() == null) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Missing one of: username, email, password"));
    }

    try {
        UserResponse response = userService.login(request);

        // Add status check here
        if (response.getStatus() == Status.DISABLED) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Your account has been disabled. Please contact administrator."));
        }

        if (response.getStatus() == Status.LOCKED) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Your account is locked. Please contact administrator."));
        }

        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "userId", response.getUser_id(),
                "username", response.getUsername(),
                "email", response.getEmail(),
                "role", response.getRole(),
                "status", response.getStatus()
//                "schoolId", response.getSchoolId()
        ));

    } catch (RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", e.getMessage()));
    }
}

    @GetMapping("/{userId}")
    public ResponseEntity<Object> findById(@PathVariable Long userId) {
        Optional<User> userOpt = userService.findById(userId);
        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "User not found"));
        }
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequest dto) {
        userService.createUser(dto);
        return ResponseEntity.ok("User created");
    }


    @GetMapping("/username/{username}")
    public ResponseEntity<User> getByUsername(@PathVariable String username) {
        return userService.findByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<User> getByEmail(@PathVariable String email) {
        return userService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/headmasters")
    public ResponseEntity<List<User>> getAllHeadmasters() {
        return ResponseEntity.ok(userService.findAllHeadmasters());
    }

    @GetMapping("/teachers")
    public ResponseEntity<List<User>> getAllTeachers() {
        return ResponseEntity.ok(userService.findAllTeachers());
    }

    @GetMapping("/headmaster/{headmasterId}/teachers")
    public ResponseEntity<List<User>> getTeachersByHeadmaster(@PathVariable Long headmasterId) {
        return ResponseEntity.ok(userService.findTeachersByHeadmasterId(headmasterId));
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> getTotalUsers() {
        return ResponseEntity.ok(userService.getTotalUsers());
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable Role role) {
        return ResponseEntity.ok(userService.getUsersByRole(role));
    }

    @GetMapping("/role/{role}/count")
    public ResponseEntity<Integer> getTotalUsersByRole(@PathVariable Role role) {
        return ResponseEntity.ok(userService.getTotalUsersByRole(role));
    }

    @GetMapping("/exists/username/{username}")
    public ResponseEntity<Boolean> checkUsernameExists(@PathVariable String username) {
        return ResponseEntity.ok(userService.existsByUsername(username));
    }

    @GetMapping("/exists/email/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        return ResponseEntity.ok(userService.existsByEmail(email));
    }
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
//        Optional<User> existingUserOpt = userService.findById(id);
//        if (existingUserOpt.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(Map.of("error", "User not found"));
//        }
//
//        User existingUser = existingUserOpt.get();
//
//        // Update allowed fields — example:
//        existingUser.setFirstName(updatedUser.getFirstName());
//        existingUser.setSecondName(updatedUser.getSecondName());
//        existingUser.setLastName(updatedUser.getLastName());
//        existingUser.setUsername(updatedUser.getUsername());
//        existingUser.setEmail(updatedUser.getEmail());
//        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
//        existingUser.setAddress(updatedUser.getAddress());
//        existingUser.setGender(updatedUser.getGender());
//        existingUser.setRole(updatedUser.getRole());
//        // If you want to allow password update, encode it properly:
//        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
//            String encodedPassword = passwordEncoder.encode(updatedUser.getPassword());
//            existingUser.setPassword(encodedPassword);
//        }
//
//        User savedUser = userService.saveUser(existingUser);
//        return ResponseEntity.ok(savedUser);
//    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @RequestBody User updatedUser) {

        Optional<User> existingUserOpt = userService.findById(id);
        if (existingUserOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "User not found"));
        }

        User existingUser = existingUserOpt.get();

        // Update allowed fields
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setSecondName(updatedUser.getSecondName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setGender(updatedUser.getGender());
        existingUser.setDateOfBirth(updatedUser.getDateOfBirth());

        // Explicitly ignore username, password, and role
        // No need to set them as they remain unchanged

        // Validate email uniqueness (if changed)
        if (!existingUser.getEmail().equals(updatedUser.getEmail())) {
            if (userService.existsByEmail(updatedUser.getEmail())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "Email is already in use"));
            }
        }

        User savedUser = userService.saveUser(existingUser);
        return ResponseEntity.ok(savedUser);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void deleteUser(@PathVariable @Min(1) Long id) {
//        userService.deleteUser(id, Status.DELETED);
//    }

    @PostMapping("/{userId}/change-password")
    public ResponseEntity<?> changePassword(
            @PathVariable Long userId,
            @RequestBody PasswordChangeRequest request) {
        try {
            userService.changePassword(userId, request.getCurrentPassword(), request.getNewPassword());
            return ResponseEntity.ok("Password changed successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
