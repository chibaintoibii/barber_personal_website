package org.islom.barber_personal_website.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.islom.barber_personal_website.enums.Role;

@Getter
@AllArgsConstructor
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private Role role;
}