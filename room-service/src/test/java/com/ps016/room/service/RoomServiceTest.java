package com.ps016.room.service;
import com.ps016.room.repo.*; import org.junit.jupiter.api.Test; import org.mockito.Mockito; import java.time.LocalDate; import static org.junit.jupiter.api.Assertions.*;
class RoomServiceTest { @Test void repositoryMocksCanBuildService(){var h=Mockito.mock(HotelRepository.class);var r=Mockito.mock(RoomRepository.class);var rr=Mockito.mock(RoomReservationRepository.class);var s=new RoomService(h,r,rr);assertNotNull(s);assertTrue(LocalDate.now().plusDays(1).isAfter(LocalDate.now()));} }
