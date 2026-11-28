package com.ps016.booking.repo;

import com.ps016.booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserIdOrderByCheckInDesc(Long userId);

    long countByStatus(String status);
}