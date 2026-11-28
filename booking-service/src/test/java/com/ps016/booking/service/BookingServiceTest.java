package com.ps016.booking.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.client.WebClient;

import com.ps016.booking.repo.BookingRepository;
import com.ps016.booking.repo.HospitalityRepository;

class BookingServiceTest {

    @Test
    void serviceConstructsWithLoadBalancedClient() {

        BookingRepository bookingRepository =
                Mockito.mock(BookingRepository.class);

        HospitalityRepository hospitalityRepository =
                Mockito.mock(HospitalityRepository.class);

        WebClient.Builder webClientBuilder =
                WebClient.builder();

        BookingService service =
                new BookingService(
                        bookingRepository,
                        hospitalityRepository,
                        webClientBuilder
                );

        assertNotNull(service);
    }
}