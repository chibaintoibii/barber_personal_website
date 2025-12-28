package org.islom.barber_personal_website.service;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.islom.barber_personal_website.entity.redis.OtpData;
import org.islom.barber_personal_website.entity.redis.RateLimit;
import org.islom.barber_personal_website.exception.OtpException;
import org.islom.barber_personal_website.exception.RateLimitException;
import org.islom.barber_personal_website.repository.redis.OtpRedisRepository;
import org.islom.barber_personal_website.repository.redis.RateLimitRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OtpService {
    private final OtpRedisRepository otpRedisRepository;
    private final RateLimitRepository rateLimitRepository;
    @Value("${otp.expiry-seconds:300}") // 5 minutes
    private Long otpExpirySeconds;

    @Value("${otp.max-attempts:3}")
    private int maxAttempts;

    @Value("${otp.rate-limit.max-requests:3}")
    private int maxRateLimitRequests;

    @Async
    public void generateAndSendOtp(String phoneNumber) {
        checkRateLimit(phoneNumber);

        deleteExistingOTPs(phoneNumber);

        String code = generateOtpCode();
        OtpData otpData = OtpData.builder()
                .id(OtpData.generateId(phoneNumber))
                .phoneNumber(phoneNumber)
                .code(code)
                .createdAt(LocalDateTime.now())
                .attemptCount(0)
                .ttl(otpExpirySeconds)
                .build();

        otpRedisRepository.save(otpData);
        incrementRateLimit(phoneNumber);
        log.info("OTP generated for {}: {}", phoneNumber, code);
        sendSms(phoneNumber, code);
    }

    @Value("${otp.rate-limit.window-seconds:60}")
    private Long rateLimitWindowSeconds;
    private final SecureRandom secureRandom = new SecureRandom();

    public boolean verifyOtp(String phoneNumber, String otpCode) {
        Optional<OtpData> otpDataOpt = otpRedisRepository.findFirstByPhoneNumberOrderByCreatedAtDesc(phoneNumber);
        if (otpDataOpt.isEmpty()) {
            log.warn("No OTP found for {}", phoneNumber);
            return false;
        }
        OtpData otpData = otpDataOpt.get();
        if (otpData.getAttemptCount() >= maxAttempts) {
            log.warn("Max OTP attempts exceeded for {}", phoneNumber);
            otpRedisRepository.delete(otpData);
            throw new OtpException("Max OTP attempts exceeded for " + phoneNumber);
        }

        if (!otpData.getCode().equals(otpCode)) {
            otpData.setAttemptCount(otpData.getAttemptCount() + 1);
            otpRedisRepository.save(otpData);
            log.warn("Invalid OTP code for {}, attempts: {}", phoneNumber, otpData.getAttemptCount());
            return false;
        }
        otpRedisRepository.delete(otpData);
        log.info("OTP verified successfully for {}", phoneNumber);
        return true;

    }
    @SneakyThrows
    private void sendSms(String phoneNumber, String code) {
        //todo: integrate with SMS provider like twilio or eskiz.uz
        Thread.sleep(5000); // Simulate delay
        log.info("SMS sent to {}: Your OTP code is {}", phoneNumber, code);
    }

    private void incrementRateLimit(String phoneNumber) {
        Optional<RateLimit> rateLimitOtp = rateLimitRepository.findById(phoneNumber);
        RateLimit rateLimit;
        if (rateLimitOtp.isPresent()) {
            rateLimit = rateLimitOtp.get();
            rateLimit.setRequestCount(rateLimit.getRequestCount() + 1);
        } else {
            rateLimit = RateLimit.builder()
                    .phoneNumber(phoneNumber)
                    .requestCount(1)
                    .ttl(rateLimitWindowSeconds)
                    .build();
        }
        rateLimitRepository.save(rateLimit);
    }

    private String generateOtpCode() {
        return String.format("%06d", secureRandom.nextInt(1_000_000));
    }

    private void deleteExistingOTPs(String phoneNumber) {
        otpRedisRepository.deleteAll(otpRedisRepository
                .findByPhoneNumber(phoneNumber));
    }

    private void checkRateLimit(String phoneNumber) {
        Optional<RateLimit> rateLimitOpt = rateLimitRepository.findById(phoneNumber);
        if (rateLimitOpt.isPresent()) {
            RateLimit rateLimit = rateLimitOpt.get();
            if (rateLimit.getRequestCount() >= maxRateLimitRequests) {
                log.warn("Rate limit exceeded for {}", phoneNumber);
                throw new RateLimitException("Rate limit exceeded. Please try again later.");
            }
        }
    }
}
