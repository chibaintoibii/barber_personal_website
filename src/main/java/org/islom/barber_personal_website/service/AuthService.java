package org.islom.barber_personal_website.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.islom.barber_personal_website.dto.AuthResponse;
import org.islom.barber_personal_website.dto.SendOtpRequest;
import org.islom.barber_personal_website.dto.UserInfo;
import org.islom.barber_personal_website.dto.VerifyOtpRequest;
import org.islom.barber_personal_website.entity.UserEntity;
import org.islom.barber_personal_website.enums.Role;
import org.islom.barber_personal_website.security.JwtService;
import org.islom.barber_personal_website.security.OtpAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final OtpService otpService;
    private final JwtService jwtService;
    private final UserService userService;
    private final ExecutorService executor = Executors.newFixedThreadPool(5);

    public void sendOtp(SendOtpRequest request) {
        log.info("Sending OTP to: {}", request.phoneNumber());
        CompletableFuture<Void> future = CompletableFuture.
                runAsync(() -> otpService.generateAndSendOtp(request.phoneNumber()), executor)
                .exceptionally(ex -> {
                    log.error("Failed to send OTP to {}: {}", request.phoneNumber(), ex.getMessage());
                    return null;
                });
        future.join();
    }

    public AuthResponse verifyOtpAndLogin(VerifyOtpRequest request) {
        log.info("Verifying OTP for: {}", request.phoneNumber());
        OtpAuthenticationToken authRequest = new OtpAuthenticationToken(
                request.phoneNumber(),
                request.otpCode()
        );

        Authentication authentication = authenticationManager.authenticate(authRequest);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwtToken = jwtService.generateToken(authentication.getPrincipal().toString());

        UserEntity user = userService.findByPhoneNumber(request.phoneNumber())
                .orElseThrow(() -> new RuntimeException("User should exist after OTP verification"));
        log.info("User logged in successfully: {}", request.phoneNumber());
        UserInfo userInfo = new UserInfo(
                user.getId(),
                user.getPhoneNumber(),
                (Objects.toString(user.getLastName(), "") + " " +
                        Objects.toString(user.getFirstName(), "")).trim(),
                Role.CUSTOMER.name()
        );
        return new AuthResponse(jwtToken, jwtService.getExpirationTime() / 1000, userInfo);
    }

}
