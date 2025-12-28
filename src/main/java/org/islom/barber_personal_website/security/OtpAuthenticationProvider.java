package org.islom.barber_personal_website.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.islom.barber_personal_website.dto.CreateUserRequest;
import org.islom.barber_personal_website.entity.UserEntity;
import org.islom.barber_personal_website.enums.Role;
import org.islom.barber_personal_website.service.OtpService;
import org.islom.barber_personal_website.service.UserService;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OtpAuthenticationProvider implements AuthenticationProvider {
    private final OtpService otpService;
    private final UserService userService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String phoneNumber = (String) authentication.getPrincipal();
        String otpCode = (String) authentication.getCredentials();

        log.info("Authenticating user with phone: {}", phoneNumber);

        boolean isValid = otpService.verifyOtp(phoneNumber, otpCode);
        if (!isValid) {
            log.warn("Invalid OTP for phone: {}", phoneNumber);
            throw new BadCredentialsException("Invalid or expired OTP code");
        }

        UserEntity user = userService.findByPhoneNumber(phoneNumber)
                .orElseGet(() -> userService.createUser(new CreateUserRequest(
                        null,
                        null,
                        phoneNumber,
                        null,
                        Role.CUSTOMER
                )));

        if (!user.isEnabled()) {
            log.warn("User account is disabled for phone: {}", phoneNumber);
            throw new BadCredentialsException("User account is disabled");
        }

        log.info("User authenticated successfully: {}", phoneNumber);
        return new OtpAuthenticationToken(phoneNumber, user.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return OtpAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
