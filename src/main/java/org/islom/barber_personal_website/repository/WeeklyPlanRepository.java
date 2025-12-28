package org.islom.barber_personal_website.repository;

import org.islom.barber_personal_website.entity.WeeklyPlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeeklyPlanRepository extends JpaRepository<WeeklyPlanEntity, Long> {
}
