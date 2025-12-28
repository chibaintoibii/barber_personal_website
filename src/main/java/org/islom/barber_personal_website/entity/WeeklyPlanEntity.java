package org.islom.barber_personal_website.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.islom.barber_personal_website.enums.WeeklyPlanStatus;

import java.time.LocalDate;

@Entity
@Table(name = "weekly_plans")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WeeklyPlanEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "start_date")
    private LocalDate startDate;

    @Column(nullable = false, name = "end_date")
    private LocalDate endDate;

    @Column(name = "created_from_previous", nullable = false)
    private boolean createdFromPrevious = false;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private WeeklyPlanStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barber_id", nullable = false)
    private UserEntity barber;
}
