package org.islom.barber_personal_website.repository;

import org.islom.barber_personal_website.entity.BookingEntity;
import org.islom.barber_personal_website.entity.DailyPlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
}
