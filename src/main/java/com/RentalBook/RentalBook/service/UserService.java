package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.dto.UserRequest;
import com.RentalBook.RentalBook.dto.UserResponse;
import com.RentalBook.RentalBook.model.Headmaster;
import com.RentalBook.RentalBook.model.School;
import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.model.enums.Gender;
import com.RentalBook.RentalBook.model.enums.Role;
import com.RentalBook.RentalBook.model.enums.Status;
import com.RentalBook.RentalBook.repository.HeadmasterRepository;
import com.RentalBook.RentalBook.repository.SchoolRepository;
import com.RentalBook.RentalBook.repository.TeacherRepository;
import com.RentalBook.RentalBook.repository.UserRepository;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Data
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    // test or delete
    private final EmailService emailService;


    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private HeadmasterRepository headmasterRepository;

    @Autowired
    private SchoolRepository schoolRepository;

    @Autowired
    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, EmailService emailService) { // Add this parameter
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }
//    @Autowired
//    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.passwordEncoder = passwordEncoder;
//
//    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
//    public UserResponse login(UserRequest request) {
//        User user = userRepository.findByUsername(request.getUsername())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        user.setLastLogin(LocalDateTime.now());
//        userRepository.save(user);
//
//        return new UserResponse(
//                user.getUser_id(),
//                user.getFirstName(),
//                user.getSecondName(),
//                user.getLastName(),
//                user.getUsername(),
//                user.getEmail(),
//                user.getAddress(),
//                user.getPhoneNumber(),
//                user.getDateOfBirth(),
//                user.getGender(),
//                user.getRole(),
//                user.getStatus()
//
//        );
//    }

public UserResponse login(UserRequest request) {
    // Find user by username
    User user = userRepository.findByUsername(request.getUsername())
            .orElseThrow(() -> new RuntimeException("User not found"));

    // Check account status first (security best practice)
    if (user.getStatus() == Status.DISABLED) {
        throw new RuntimeException("Your account has been disabled. Please contact administrator.");
    }

    if (user.getStatus() == Status.LOCKED) {
        throw new RuntimeException("Your account is temporarily locked. Please try again later or contact support.");
    }

    // Verify password
    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid username or password");
    }

    // Check if account is active
    if (user.getStatus() != Status.isActive) {
        throw new RuntimeException("Your account is not active. Please contact administrator.");
    }

    // Update last login timestamp
    user.setLastLogin(LocalDateTime.now());
    userRepository.save(user);

    return new UserResponse(
            user.getUser_id(),
            user.getFirstName(),
            user.getSecondName(),
            user.getLastName(),
            user.getUsername(),
            user.getEmail(),
            user.getAddress(),
            user.getPhoneNumber(),
            user.getDateOfBirth(),
            user.getGender(),
            user.getRole(),
            user.getStatus()
//            user.getSchool() != null ? user.getSchool().getSchool_id() : null
    );
}
//
//public void createUser(UserRequest dto) {
//    if (userRepository.existsByUsername(dto.getUsername())) {
//        throw new RuntimeException("Username already exists");
//    }
//    if (userRepository.existsByEmail(dto.getEmail())) {
//        throw new RuntimeException("Email already exists");
//    }
//
//    User user = new User();
//    user.setFirstName(dto.getFirstName());
//    user.setSecondName(dto.getSecondName());
//    user.setLastName(dto.getLastName());
//    user.setUsername(dto.getUsername());
//    user.setPassword(passwordEncoder.encode(dto.getPassword()));
//    user.setEmail(dto.getEmail());
//    user.setGender(dto.getGender());
//    user.setDateOfBirth(dto.getDateOfBirth());
//    user.setPhoneNumber(dto.getPhoneNumber());
//    user.setAddress(dto.getAddress());
//    user.setRole(dto.getRole());
////    user.setStatus(Status.isActive); // Set default status
//
//    userRepository.save(user);
//
//    if (dto.getRole() == Role.TEACHER) {
//        if (dto.getSchool_id() == null) throw new RuntimeException("School ID is required for TEACHER");
//
//        School school = schoolRepository.findById(dto.getSchool_id())
//                .orElseThrow(() -> new RuntimeException("School not found"));
//
//        Teacher teacher = new Teacher();
//        teacher.setUser(user);
//        teacher.setSchool(school);
//        teacherRepository.save(teacher);
//    } else if (dto.getRole() == Role.HEADMASTER) {
//        if (dto.getSchool_id() == null) throw new RuntimeException("School ID is required for HEADMASTER");
//
//        School school = schoolRepository.findById(dto.getSchool_id())
//                .orElseThrow(() -> new RuntimeException("School not found"));
//
//        Headmaster headmaster = new Headmaster();
//        headmaster.setUser(user);
//        headmaster.setSchool(school);
//        headmasterRepository.save(headmaster);
//    }
//    // Send email with credentials test or delete
//    sendUserCredentialsEmail(user, dto.getPassword());
//}

    public void createUser(UserRequest dto) {
        // Validate unique fields
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Create and save user
        User user = mapDtoToUser(dto);
        userRepository.save(user);

        // Handle school association based on role
        associateUserWithSchool(dto, user);

        // Send credentials email
        sendUserCredentialsEmail(user, dto.getPassword());
    }

    private User mapDtoToUser(UserRequest dto) {
        return User.builder()
                .firstName(dto.getFirstName())
                .secondName(dto.getSecondName())
                .lastName(dto.getLastName())
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .email(dto.getEmail())
                .gender(dto.getGender())
                .dateOfBirth(dto.getDateOfBirth())
                .phoneNumber(dto.getPhoneNumber())
                .address(dto.getAddress())
                .role(dto.getRole())
                .status(Status.isActive)
                .build();
    }

    private void associateUserWithSchool(UserRequest dto, User user) {
        if (dto.getRole() == Role.TEACHER || dto.getRole() == Role.HEADMASTER) {
            if (dto.getSchool_id() == null) {
                throw new RuntimeException("School ID is required for " + dto.getRole());
            }

            School school = schoolRepository.findById(dto.getSchool_id())
                    .orElseThrow(() -> new RuntimeException("School not found"));

            // Set school directly on user (simpler approach)
            user.setSchool(school);
            userRepository.save(user); // Update user with school reference

            // Optional: Still create teacher/headmaster records if needed elsewhere
            if (dto.getRole() == Role.TEACHER) {
                Teacher teacher = new Teacher();
                teacher.setUser(user);
                teacher.setSchool(school);
                teacherRepository.save(teacher);
            } else if (dto.getRole() == Role.HEADMASTER) {
                Headmaster headmaster = new Headmaster();
                headmaster.setUser(user);
                headmaster.setSchool(school);
                headmasterRepository.save(headmaster);
            }
        }
    }

    //test or delete for email
    private void sendUserCredentialsEmail(User user, String plainPassword) {
        String subject = "Your Account Credentials";
        String message = String.format(
                "Dear %s %s,\n\n" +
                        "Your account has been created successfully.\n\n" +
                        "Here are your login credentials:\n" +
                        "Username: %s\n" +
                        "Password: %s\n\n" +
                        "Please change your password after first login.\n\n" +
                        "Best regards click the link to login now http://localhost:3000,\n" +
                        "School Rental Book Team",
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                plainPassword
        );

        emailService.sendEmail(user.getEmail(), subject, message);
    }


    // Status-related methods
    @Transactional
    public void updateUserStatus(Long userId, Status status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        if (user.getStatus() == status) {
            throw new RuntimeException("User already has status: " + status);
        }

        // Additional business rules for status transitions
        if (status == Status.DISABLED && user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Cannot disable admin users");
        }

        user.setStatus(status);
        userRepository.save(user);
    }

    public Status getUserStatus(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"))
                .getStatus();
    }


    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> findAllHeadmasters() {
        return userRepository.findAllHeadmasters();
    }

    public List<User> findAllTeachers() {
        return userRepository.findAllTeachers();
    }

    public List<User> findTeachersByHeadmasterId(Long headmasterId) {
        return userRepository.findTeachersByHeadmasterId(headmasterId);
    }

    public Integer getTotalUsers() {
        return userRepository.getTotalUsers();
    }

    public List<User> getUsersByRole(Role role) {
        return userRepository.getUsersByRole(role.name());
    }

    public Integer getTotalUsersByRole(Role role) {
        return userRepository.getTotalUsersByRole(role.name());
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long user_id) {
        userRepository.deleteById(user_id);
    }



    public Optional<User> findById(Long id) {
        return userRepository.findUserById(id);
    }


    public void changePassword(Long userId, String currentPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Verify current password
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        // Validate new password
        if (newPassword.length() < 8) {
            throw new RuntimeException("Password must be at least 8 characters");
        }

        // Update password
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // You might want to add additional logic here, like:
        // - Force logout of all sessions
        // - Send password change notification email
    }

}