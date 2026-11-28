package com.ps016.room;

import com.ps016.room.model.Hotel;
import com.ps016.room.model.Room;
import com.ps016.room.repo.HotelRepository;
import com.ps016.room.repo.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RoomServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoomServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(HotelRepository hotels, RoomRepository rooms) {
        return args -> {

            if (hotels.count() == 0) {

                Hotel h1 = hotels.save(
                        new Hotel(
                                null,
                                "Sage Grand Residency",
                                "Vijayawada",
                                "A calm modern city hotel with a garden lounge.",
                                4.5,
                                "WiFi, Pool, Breakfast, Parking"
                        )
                );

                Hotel h2 = hotels.save(
                        new Hotel(
                                null,
                                "Azure Bay Suites",
                                "Visakhapatnam",
                                "Contemporary suites close to the beach.",
                                4.7,
                                "WiFi, Sea View, Gym, Restaurant"
                        )
                );

                Hotel h3 = hotels.save(
                        new Hotel(
                                null,
                                "Buttercup Palace",
                                "Hyderabad",
                                "Boutique hospitality with warm interiors.",
                                4.4,
                                "WiFi, Spa, F&B, Conference Hall"
                        )
                );

                Hotel h4 = hotels.save(
                        new Hotel(
                                null,
                                "Meadow Leaf Inn",
                                "Tirupati",
                                "Comfortable rooms for family and pilgrimage stays.",
                                4.3,
                                "WiFi, Parking, Restaurant"
                        )
                );

                saveRoom(rooms, h1, "101", "Deluxe", 3200, 2);
                saveRoom(rooms, h1, "102", "Deluxe", 3400, 2);
                saveRoom(rooms, h1, "201", "Suite", 5200, 4);

                saveRoom(rooms, h2, "301", "Sea View", 4800, 2);
                saveRoom(rooms, h2, "302", "Sea View", 5000, 2);
                saveRoom(rooms, h2, "401", "Family Suite", 6800, 5);

                saveRoom(rooms, h3, "501", "Executive", 4200, 2);
                saveRoom(rooms, h3, "502", "Executive", 4500, 2);
                saveRoom(rooms, h3, "601", "Presidential", 8500, 4);

                saveRoom(rooms, h4, "701", "Standard", 2200, 2);
                saveRoom(rooms, h4, "702", "Family", 3600, 4);
            }
        };
    }

    private static void saveRoom(
            RoomRepository r,
            Hotel h,
            String n,
            String type,
            double price,
            int cap
    ) {
        r.save(
                new Room(
                        null,
                        h.getId(),
                        n,
                        type,
                        price,
                        cap,
                        "AVAILABLE"
                )
        );
    }
}