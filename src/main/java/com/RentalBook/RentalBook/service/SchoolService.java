package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Classroom;
import com.RentalBook.RentalBook.model.School;
import com.RentalBook.RentalBook.repository.SchoolRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Data
public class SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;


    public List<School> getAllSchools() {
        return schoolRepository.findAllSchools();
    }

    public Optional<School> getSchoolById(Long id) {
        return schoolRepository.findSchoolById(id);
    }

    public List<Classroom> getClassroomsBySchoolId(Long schoolId) {
        return schoolRepository.findClassroomsBySchoolId(schoolId);
    }

    public boolean schoolExistsByCode(String code) {
        return schoolRepository.existsByCode(code);
    }

    public Optional<School> findByCode(String code) {
        return schoolRepository.findByCode(code);
    }

    public Optional<School> findByHeadmaster(Long headmasterId) {
        return schoolRepository.findByHeadmaster(headmasterId);
    }

    public List<School> findAllActiveSchools() {
        return schoolRepository.findAllActiveSchools();
    }

    public School save(School school) {
        return schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        schoolRepository.deleteById(id);
    }
}
