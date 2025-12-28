package org.islom.barber_personal_website.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.islom.barber_personal_website.enums.BookingStatus;

import java.time.LocalDate;

@Table(name = "bookings")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private UserEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "time_slot_id", nullable = false)
    private TimeSlotEntity timeSlot;

    @Column(nullable = false, name = "booking_date")
    private LocalDate bookingDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consecutive_time_slot_id")
    private TimeSlotEntity consecutiveTimeSlot;

    @Column(nullable = false)
    private BookingStatus status;
}
