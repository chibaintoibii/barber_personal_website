package org.islom.barber_personal_website.dto;

public record UserInfo(
        Long id,
        String phoneNumber,
        String fullName,
        String role
) {
}