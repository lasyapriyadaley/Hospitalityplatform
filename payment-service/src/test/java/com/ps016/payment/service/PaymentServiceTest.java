package com.ps016.payment.service;
import com.ps016.payment.repo.PaymentRepository; import org.junit.jupiter.api.Test; import org.mockito.Mockito; import static org.junit.jupiter.api.Assertions.*;
class PaymentServiceTest {@Test void invalidCardIsRejected(){var s=new PaymentService(Mockito.mock(PaymentRepository.class));assertThrows(IllegalArgumentException.class,()->s.charge(1L,2L,1000,"12"));}}
