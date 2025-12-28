package org.islom.barber_personal_website.repository;

import org.islom.barber_personal_website.entity.TimeSlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlotEntity,Long> {
}
