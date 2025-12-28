package org.islom.barber_personal_website.dto;

public record AuthResponse(
        String token,
        Long expiresIn,
        UserInfo user

) {
}
