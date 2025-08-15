package com.RentalBook.RentalBook.service;

import com.RentalBook.RentalBook.model.Headmaster;
import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.repository.HeadmasterRepository;
import com.RentalBook.RentalBook.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@Data
public class HeadmasterService {

    @Autowired
    private UserRepository userRepository;
    private final HeadmasterRepository headmasterRepository;

    public Optional<Headmaster> getHeadmaster(Long userId) {
        return headmasterRepository.getHeadmaster(userId);
    }

    public Optional<Headmaster> getHeadmasterSchool(Long userId) {
        return headmasterRepository.getHeadmasterSchool(userId);
    }

    public Optional<Headmaster> findBySchoolId(Long schoolId) {
        return headmasterRepository.findBySchoolId(schoolId);
    }

    public List<User> getAllHeadmasters() {
        return userRepository.findAllHeadmasters();
    }

    public Headmaster save(Headmaster headmaster) {
        return headmasterRepository.save(headmaster);
    }

    public void deleteHeadmaster(Long id) {
        userRepository.deleteById(id);
    }
}
