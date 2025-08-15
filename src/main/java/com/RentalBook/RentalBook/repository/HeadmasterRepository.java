package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.Headmaster;
import com.RentalBook.RentalBook.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HeadmasterRepository extends JpaRepository<Headmaster, Long> {

    @Query(value = "SELECT h.* FROM headmaster_tb h JOIN users_tb u ON h.user_id = u.user_id WHERE u.user_id = ?1", nativeQuery = true)
    Optional<Headmaster> getHeadmaster(Long userId);

    @Query(value = "SELECT h.* FROM headmaster_tb h JOIN school_tb s ON h.school_id = s.school_id WHERE h.user_id = ?1", nativeQuery = true)
    Optional<Headmaster> getHeadmasterSchool(Long userId);

    @Query(value = "SELECT h.* FROM headmaster_tb h WHERE h.school_id = ?1", nativeQuery = true)
    Optional<Headmaster> findBySchoolId(Long schoolId);
}
