package org.islom.barber_personal_website.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SendOtpRequest(
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^\\+998[0-9]{9}$", message = "Invalid Uzbek phone number")
        String phoneNumber
) {
}
