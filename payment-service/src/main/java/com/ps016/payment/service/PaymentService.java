package com.ps016.payment.service;

import com.ps016.payment.model.Payment;
import com.ps016.payment.repo.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository r) {
        repo = r;
    }

    public Payment charge(Long bookingId, Long userId, double amount, String card) {

        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if (card == null || card.replaceAll("\\D", "").length() < 4)
            throw new IllegalArgumentException("Enter a valid demo card number");

        Payment p = new Payment(
                null,
                bookingId,
                userId,
                amount,
                "SUCCESS",
                "CARD",
                "PS16-TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                LocalDateTime.now()
        );

        return repo.save(p);
    }

    public Map<String, Object> refund(Long bookingId) {

        repo.findByBookingId(bookingId).ifPresent(p -> {
            p.setStatus("REFUNDED");
            repo.save(p);
        });

        return Map.of(
                "success", true,
                "bookingId", bookingId
        );
    }

    public Map<String, Object> summary() {

        return Map.of(
                "successful", repo.countByStatus("SUCCESS"),
                "refunded", repo.countByStatus("REFUNDED"),
                "totalTransactions", repo.count()
        );
    }

    public List<Payment> all() {
        return repo.findAll();
    }
}