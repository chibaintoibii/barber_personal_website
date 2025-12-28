package org.islom.barber_personal_website.repository.redis;

import org.islom.barber_personal_website.entity.redis.RateLimit;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RateLimitRepository extends CrudRepository<RateLimit, String> {
}
