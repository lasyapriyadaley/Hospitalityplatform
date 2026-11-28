package com.ps016.room.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "room_reservations")
public class RoomReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Long roomId;
    Long bookingId;
    LocalDate checkIn;
    LocalDate checkOut;
    String status;

    public RoomReservation() {
    }

    public RoomReservation(
            Long id,
            Long roomId,
            Long bookingId,
            LocalDate checkIn,
            LocalDate checkOut,
            String status
    ) {
        this.id = id;
        this.roomId = roomId;
        this.bookingId = bookingId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public String getStatus() {
        return status;
    }
}