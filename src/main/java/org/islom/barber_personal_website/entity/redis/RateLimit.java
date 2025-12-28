package org.islom.barber_personal_website.entity.redis;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@RedisHash("rate_limit")
public class RateLimit {

    @Id
    private String phoneNumber;

    private int requestCount;

    @TimeToLive
    private Long ttl; // seconds
}
