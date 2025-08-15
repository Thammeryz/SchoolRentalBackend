package com.RentalBook.RentalBook.dto;
import com.RentalBook.RentalBook.model.enums.Gender;
import com.RentalBook.RentalBook.model.enums.Role;
import com.RentalBook.RentalBook.model.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    private String firstName;
    private String secondName;
    private String lastName;
    private String password;
    private String username;
    private String email;
    private String address;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Gender gender;
    private Role role;
    private Status status;

    private Long school_id; // only used for TEACHER or HEADMASTER


}
