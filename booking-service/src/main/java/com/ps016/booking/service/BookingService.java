package com.ps016.booking.service;

import com.ps016.booking.model.*;
import com.ps016.booking.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.*;
import java.util.*;

@Service
public class BookingService {

    private final BookingRepository repo;
    private final HospitalityRepository hospitality;
    private final WebClient.Builder web;

    public BookingService(BookingRepository r, HospitalityRepository h, WebClient.Builder web) {
        repo = r;
        hospitality = h;
        this.web = web;
    }

    public Booking create(Long userId, String userName, String userEmail, CreateRequest r) {
        if (!r.checkOut.isAfter(r.checkIn))
            throw new IllegalArgumentException("Check-out must be after check-in");

        Map room = web.build().get()
                .uri("http://room-service/api/rooms/hotels/{id}?checkIn={in}&checkOut={out}",
                        r.hotelId, r.checkIn, r.checkOut)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        if (room == null)
            throw new IllegalStateException("Hotel not available");

        List<Map> rooms = (List<Map>) room.get("rooms");

        Map selected = rooms.stream()
                .filter(x -> String.valueOf(x.get("id")).equals(String.valueOf(r.roomId)))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Selected room is not available"));

        long nights = Duration.between(
                r.checkIn.atStartOfDay(),
                r.checkOut.atStartOfDay()
        ).toDays();

        double amount = ((Number) selected.get("price")).doubleValue() * nights;

        Booking b = new Booking(
                null,
                userId,
                userName,
                userEmail,
                r.hotelId,
                (String) room.get("name"),
                r.roomId,
                String.valueOf(selected.get("roomNumber")),
                String.valueOf(selected.get("type")),
                amount,
                r.checkIn,
                r.checkOut,
                "PENDING",
                r.guestName,
                r.guestEmail,
                r.phone,
                r.idProofType,
                r.idProofNumber,
                r.requirements,
                r.idProofFileName,
                "PENDING"
        );

        b = repo.save(b);

        try {
            Map pay = web.build().post()
                    .uri("http://payment-service/api/payments/charge")
                    .bodyValue(Map.of(
                            "bookingId", b.getId(),
                            "userId", userId,
                            "amount", amount,
                            "cardNumber", r.cardNumber
                    ))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            b.setPaymentStatus("SUCCESS");

            Map reserve = web.build().post()
                    .uri("http://room-service/api/rooms/internal/reserve")
                    .bodyValue(Map.of(
                            "roomId", r.roomId,
                            "bookingId", b.getId(),
                            "checkIn", r.checkIn,
                            "checkOut", r.checkOut
                    ))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            b.setStatus("CONFIRMED");

            return repo.save(b);

        } catch (Exception e) {
            try {
                web.build().post()
                        .uri("http://payment-service/api/payments/refund/{bookingId}", b.getId())
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();
            } catch (Exception ignored) {
            }

            b.setStatus("FAILED");
            b.setPaymentStatus("FAILED");

            return repo.save(b);
        }
    }

    public List<Booking> mine(Long userId) {
        return repo.findByUserIdOrderByCheckInDesc(userId);
    }

    public List<Booking> all() {
        return repo.findAll();
    }

    public Map<String, Object> summary() {
        long confirmed = repo.countByStatus("CONFIRMED"),
                pending = repo.countByStatus("PENDING"),
                failed = repo.countByStatus("FAILED");

        Map room = web.build()
                .get()
                .uri("http://room-service/api/rooms/all")
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        Map pay = web.build()
                .get()
                .uri("http://payment-service/api/payments/admin/summary")
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        return Map.of(
                "confirmedBookings", confirmed,
                "bookedRooms", confirmed,
                "pendingBookings", pending,
                "failedBookings", failed,
                "roomInventory", room,
                "paymentSummary", pay,
                "staff", hospitality.staff(),
                "housekeeping", hospitality.housekeeping(),
                "fnb", hospitality.fnb()
        );
    }

    public HousekeepingTask addHousekeeping(HousekeepingTask h) {
        if (h.getUpdatedAt() == null) {
        }

        return hospitality.saveHousekeeping(h);
    }

    public List<Staff> staff() {
        return hospitality.staff();
    }

    public List<FnbItem> fnb() {
        return hospitality.fnb();
    }

    public List<HousekeepingTask> housekeeping() {
        return hospitality.housekeeping();
    }

    public record CreateRequest(
            Long hotelId,
            Long roomId,
            LocalDate checkIn,
            LocalDate checkOut,
            String guestName,
            String guestEmail,
            String phone,
            String idProofType,
            String idProofNumber,
            String requirements,
            String idProofFileName,
            String cardNumber
    ) {
    }
}