package com.RentalBook.RentalBook.service;
import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.Rental;
import com.RentalBook.RentalBook.model.Student;
import com.RentalBook.RentalBook.model.enums.ClassName;
import com.RentalBook.RentalBook.model.enums.Stream;
import com.RentalBook.RentalBook.repository.ClassroomRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepository;

    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    public Optional<Classroom> getClassroomById(Long id) {
        return classroomRepository.findById(id);
    }

    public List<Student> getAllStudentsInClassroom(Long classroomId) {
        return classroomRepository.getAllStudentsFromClassroom(classroomId);
    }

    public List<Rental> getAllBookRentalsForClassroom(Long classroomId) {
        return classroomRepository.getAllBookRentalFromClassroom(classroomId);
    }

    public List<Classroom> getClassroomsByClassName(String className) {
        return classroomRepository.getClassroomsByClassName(className);
    }

    public Optional<Classroom> getClassroomByClassNameAndStream(ClassName className, Stream stream) {
        return classroomRepository.getClassroomsByClassNameAndStream(className.name(), stream.name());
    }




    @Transactional
    public Classroom saveClassroom(Classroom classroom) {
        // Check if classroom already exists using native query
        boolean exists = classroomRepository.existsByClassNameAndStreamAndSchoolId(
                classroom.getClass_name().name(), // Assuming ClassName is an enum
                classroom.getStream().name(),    // Assuming Stream is an enum
                classroom.getSchool().getSchool_id()
        );

        if (exists) {
            throw new IllegalArgumentException(
                    "Classroom with name " + classroom.getClass_name() +
                            ", stream " + classroom.getStream() +
                            " already exists for school " + classroom.getSchool()
            );
        }

        return classroomRepository.save(classroom);
    }

    public List<Classroom> getAvailableClassrooms(Long schoolId) {
        return classroomRepository.findBySchoolId(schoolId);
    }

    @Transactional
    public Classroom updateClassroom(Classroom classroom) {
        Classroom existing = classroomRepository.findById(classroom.getId())
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        existing.setClass_name(classroom.getClass_name());
        existing.setStream(classroom.getStream());

        return existing; // Hibernate will automatically update the entity
    }

    public void deleteClassroom(Long classroomId) {
        classroomRepository.deleteById(classroomId);
    }
}
