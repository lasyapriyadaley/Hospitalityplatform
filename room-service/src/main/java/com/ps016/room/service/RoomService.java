package com.ps016.room.service;

import com.ps016.room.model.*;
import com.ps016.room.repo.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final HotelRepository hotels;
    private final RoomRepository rooms;
    private final RoomReservationRepository reservations;

    public RoomService(
            HotelRepository h,
            RoomRepository r,
            RoomReservationRepository rr
    ) {
        hotels = h;
        rooms = r;
        reservations = rr;
    }

    public List<Map<String, Object>> search(
            String location,
            LocalDate in,
            LocalDate out
    ) {
        List<Hotel> hs = (location == null || location.isBlank())
                ? hotels.findAll()
                : hotels.findByLocationContainingIgnoreCase(location);

        return hs.stream()
                .map(h -> {
                    List<Room> available = rooms.findByHotelId(h.getId())
                            .stream()
                            .filter(r ->
                                    "AVAILABLE".equals(r.getStatus())
                                            && !reservations
                                                    .existsByRoomIdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
                                                            r.getId(),
                                                            "CONFIRMED",
                                                            out,
                                                            in
                                                    )
                            )
                            .toList();

                    if (available.isEmpty())
                        return null;

                    return hotelMap(h, available);
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public Map<String, Object> hotel(
            Long id,
            LocalDate in,
            LocalDate out
    ) {
        Hotel h = hotels.findById(id).orElseThrow();

        List<Room> available = rooms.findByHotelId(id)
                .stream()
                .filter(r ->
                        "AVAILABLE".equals(r.getStatus())
                                && (in == null
                                || out == null
                                || !reservations
                                        .existsByRoomIdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
                                                r.getId(),
                                                "CONFIRMED",
                                                out,
                                                in
                                        ))
                )
                .toList();

        return hotelMap(h, available);
    }

    private Map<String, Object> hotelMap(
            Hotel h,
            List<Room> rs
    ) {
        return Map.of(
                "id", h.getId(),
                "name", h.getName(),
                "location", h.getLocation(),
                "description", h.getDescription(),
                "rating", h.getRating(),
                "amenities", h.getAmenities(),
                "rooms", rs
        );
    }

    public Room addRoom(Room r) {
        return rooms.save(r);
    }

    public Hotel addHotel(Hotel h) {
        return hotels.save(h);
    }

    public List<Room> allRooms() {
        return rooms.findAll();
    }

    public List<Hotel> allHotels() {
        return hotels.findAll();
    }

    public synchronized Map<String, Object> reserve(
            Long roomId,
            Long bookingId,
            LocalDate in,
            LocalDate out
    ) {
        Room room = rooms.findById(roomId).orElseThrow();

        if (!"AVAILABLE".equals(room.getStatus()))
            throw new IllegalStateException("Room is not available");

        if (reservations.existsByRoomIdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
                roomId,
                "CONFIRMED",
                out,
                in
        ))
            throw new IllegalStateException("Room is already booked for these dates");

        reservations.save(
                new RoomReservation(
                        null,
                        roomId,
                        bookingId,
                        in,
                        out,
                        "CONFIRMED"
                )
        );

        return Map.of(
                "success", true,
                "roomId", roomId,
                "bookingId", bookingId
        );
    }

    public Map<String, Object> release(Long bookingId) {
        reservations.deleteByBookingId(bookingId);

        return Map.of(
                "success", true,
                "bookingId", bookingId
        );
    }
}