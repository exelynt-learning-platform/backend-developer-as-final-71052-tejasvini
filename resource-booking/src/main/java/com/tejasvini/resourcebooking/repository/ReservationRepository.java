package com.tejasvini.resourcebooking.repository;

import com.tejasvini.resourcebooking.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {
}