package com.RentalBook.RentalBook.repository;

import com.RentalBook.RentalBook.model.User;
import com.RentalBook.RentalBook.model.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User,Long> {

    @Query(value = "SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM users_tb u WHERE u.username = ?1", nativeQuery = true)
    boolean existsByUsername(String username);

    @Query(value = "SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM users_tb u WHERE u.email = ?1", nativeQuery = true)
    boolean existsByEmail(String email);

    @Query(value = "SELECT * FROM users_tb u WHERE u.username = ?1", nativeQuery = true)
    Optional<User> findByUsername(String username);

    @Query(value = "SELECT u.* FROM users_tb u JOIN school_tb s ON u.user_id = s.headmaster_id WHERE s.headmaster_id = ?1 AND u.role = 'TEACHER'", nativeQuery = true)
    List<User> findTeachersByHeadmasterId(Long headmasterId);

    @Query(value = "SELECT * FROM users_tb u WHERE u.role = 'HEADMASTER'", nativeQuery = true)
    List<User> findAllHeadmasters();

    @Query(value = "SELECT * FROM users_tb u WHERE u.role = 'TEACHER'", nativeQuery = true)
    List<User> findAllTeachers();

    @Query(value = "SELECT * FROM users_tb u WHERE u.email = ?1", nativeQuery = true)
    Optional <User> findByEmail(String email);

    @Query(value = "SELECT COUNT(*) FROM users_tb", nativeQuery = true)
    Integer getTotalUsers();

    @Query(value = "SELECT * FROM users_tb u WHERE u.role = ?1", nativeQuery = true)
    List<User> getUsersByRole(String role);

    @Query(value = "SELECT COUNT(*) FROM users_tb u WHERE u.role = ?1", nativeQuery = true)
    Integer getTotalUsersByRole(String role);

    @Query(value = "SELECT * FROM users_tb WHERE user_id = ?1", nativeQuery = true)
    Optional<User> findUserById(Long id);


//
//    @Query(nativeQuery = true,
//            value = "SELECT * FROM users_tb WHERE status = ?1")
//    List<User> findAllByStatus(String status);
//
//    @Query(nativeQuery = true,
//            value = "SELECT * FROM users_tb WHERE status IN ?1")
//    List<User> findAllByStatusIn(List<String> statuses);
}
