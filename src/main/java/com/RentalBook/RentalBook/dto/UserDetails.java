package com.RentalBook.RentalBook.dto;
import com.RentalBook.RentalBook.model.enums.Gender;
import com.RentalBook.RentalBook.model.enums.Role;
import com.RentalBook.RentalBook.model.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetails {
    private Long user_id;
    private String firstName;
    private String secondName;
    private String lastName;
    private String username;
    private String email;
    private String address;
    private String phoneNumber;
    private LocalDateTime dateOfBirth;
    private Gender gender;
    private Role role;
    private Status status;

    // Auditing fields from Trails
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;

}
