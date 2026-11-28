package com.ps016.payment.controller;

import com.ps016.payment.model.Payment;
import com.ps016.payment.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService s) {
        service = s;
    }

    @PostMapping("/charge")
    public Payment charge(@RequestBody ChargeRequest r) {
        return service.charge(r.bookingId, r.userId, r.amount, r.cardNumber);
    }

    @PostMapping("/refund/{bookingId}")
    public Map<String, Object> refund(@PathVariable Long bookingId) {
        return service.refund(bookingId);
    }

    @GetMapping("/admin/summary")
    public Map<String, Object> summary(HttpServletRequest req) {
        requireAdmin(req);
        return service.summary();
    }

    @GetMapping("/admin/all")
    public List<Payment> all(HttpServletRequest req) {
        requireAdmin(req);
        return service.all();
    }

    private void requireAdmin(HttpServletRequest r) {
        if (!"ADMIN".equals(r.getAttribute("role")))
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN,
                    "Admin only"
            );
    }

    public record ChargeRequest(
            Long bookingId,
            Long userId,
            double amount,
            String cardNumber
    ) {
    }
}