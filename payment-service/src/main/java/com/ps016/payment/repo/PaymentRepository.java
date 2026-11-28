package com.ps016.payment.repo;

import com.ps016.payment.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByBookingId(Long bookingId);

    long countByStatus(String status);
}