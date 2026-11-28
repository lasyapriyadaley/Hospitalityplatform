package com.ps016.room.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Long hotelId;
    String roomNumber;
    String type;
    double price;
    int capacity;
    String status;

    public Room() {
    }

    public Room(
            Long id,
            Long hotelId,
            String roomNumber,
            String type,
            double price,
            int capacity,
            String status
    ) {
        this.id = id;
        this.hotelId = hotelId;
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.capacity = capacity;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long v) {
        id = v;
    }

    public void setHotelId(Long v) {
        hotelId = v;
    }

    public void setRoomNumber(String v) {
        roomNumber = v;
    }

    public void setType(String v) {
        type = v;
    }

    public void setPrice(double v) {
        price = v;
    }

    public void setCapacity(int v) {
        capacity = v;
    }

    public void setStatus(String v) {
        status = v;
    }
}