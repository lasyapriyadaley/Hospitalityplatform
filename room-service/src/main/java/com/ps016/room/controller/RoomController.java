package com.ps016.room.controller;

import com.ps016.room.model.*;
import com.ps016.room.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService s) {
        service = s;
    }

    @GetMapping("/search")
    public List<Map<String, Object>> search(
            @RequestParam(required = false) String location,
            @RequestParam LocalDate checkIn,
            @RequestParam LocalDate checkOut) {

        return service.search(location, checkIn, checkOut);
    }

    @GetMapping("/hotels/{id}")
    public Map<String, Object> hotel(
            @PathVariable Long id,
            @RequestParam(required = false) LocalDate checkIn,
            @RequestParam(required = false) LocalDate checkOut) {

        return service.hotel(id, checkIn, checkOut);
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        return Map.of(
                "hotels", service.allHotels(),
                "rooms", service.allRooms()
        );
    }

    @PostMapping("/admin/hotels")
    public Hotel addHotel(@RequestBody Hotel h) {
        return service.addHotel(h);
    }

    @PostMapping("/admin/rooms")
    public Room addRoom(@RequestBody Room r) {
        return service.addRoom(r);
    }

    @PostMapping("/internal/reserve")
    public Map<String, Object> reserve(@RequestBody ReserveRequest r) {
        return service.reserve(
                r.roomId,
                r.bookingId,
                r.checkIn,
                r.checkOut
        );
    }

    @PostMapping("/internal/release/{bookingId}")
    public Map<String, Object> release(@PathVariable Long bookingId) {
        return service.release(bookingId);
    }

    public record ReserveRequest(
            Long roomId,
            Long bookingId,
            LocalDate checkIn,
            LocalDate checkOut
    ) {
    }
}