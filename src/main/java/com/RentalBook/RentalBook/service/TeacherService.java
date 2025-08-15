package com.RentalBook.RentalBook.service;
import com.RentalBook.RentalBook.model.Teacher;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.repository.TeacherRepository;
import com.RentalBook.RentalBook.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Data
public class TeacherService {

    @Autowired
    private UserRepository userRepository;
    private final TeacherRepository teacherRepository;

    public List<User> getAllTeachers() {
        return userRepository.findAllTeachers();
    }

    public User saveTeacher(User user) {
        return userRepository.save(user);
    }

    public void deleteTeacher(Long id) {
        userRepository.deleteById(id);
    }

    public Optional<Teacher> getTeacher(Long userId) {
        return teacherRepository.getTeacher(userId);
    }

    public Optional<Teacher> getTeacherSchool(Long userId) {
        return teacherRepository.getTeacherBySchool(userId);
    }

    public List<Teacher> findBySchoolId(Long schoolId) {
        return teacherRepository.findBySchoolId(schoolId);
    }

    public List<Teacher> findByClassroomId(Long classroomId) {
        return teacherRepository.findByClassroomId(classroomId);
    }
    // ✅ UPDATE Teacher's User details
    public User updateTeacher(Long userId, User updatedUser) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        user.setFirstName(updatedUser.getFirstName());
        user.setSecondName(updatedUser.getSecondName());
        user.setLastName(updatedUser.getLastName());
        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());
        user.setPhoneNumber(updatedUser.getPhoneNumber());
        user.setGender(updatedUser.getGender());
        user.setAddress(updatedUser.getAddress());
        user.setDateOfBirth(updatedUser.getDateOfBirth());

        return userRepository.save(user);
    }


}