package com.ps016.room.repo;

import com.ps016.room.model.RoomReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface RoomReservationRepository extends JpaRepository<RoomReservation, Long> {

    boolean existsByRoomIdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
            Long roomId,
            String status,
            LocalDate checkOut,
            LocalDate checkIn
    );

    void deleteByBookingId(Long bookingId);
}