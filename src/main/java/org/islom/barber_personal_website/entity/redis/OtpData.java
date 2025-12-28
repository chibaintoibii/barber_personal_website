package org.islom.barber_personal_website.entity.redis;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;
import org.springframework.data.redis.core.index.Indexed;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RedisHash("otp_codes")
@Builder
public class OtpData implements Serializable {
    @Id
    private String id;

    @Indexed
    private String phoneNumber;

    private String code;

    private LocalDateTime createdAt;

    private int attemptCount;

    @TimeToLive
    private Long ttl;

    public static String generateId(String phoneNumber) {
        return phoneNumber + ":" + System.currentTimeMillis();
    }
}