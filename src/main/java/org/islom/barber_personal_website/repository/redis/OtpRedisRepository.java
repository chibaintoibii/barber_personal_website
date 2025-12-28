package org.islom.barber_personal_website.repository.redis;

import org.islom.barber_personal_website.entity.redis.OtpData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OtpRedisRepository extends CrudRepository<OtpData, String> {
    List<OtpData> findByPhoneNumber(String phoneNumber);
    Optional<OtpData> findFirstByPhoneNumberOrderByCreatedAtDesc(String phoneNumber);

    Page<OtpData> findAll(Pageable pageable);
}
