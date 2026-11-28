package com.ps016.room.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;
    String location;

    @Column(length = 1200)
    String description;

    double rating;
    String amenities;

    public Hotel() {
    }

    public Hotel(
            Long id,
            String name,
            String location,
            String description,
            double rating,
            String amenities
    ) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.amenities = amenities;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long v) {
        id = v;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public double getRating() {
        return rating;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setName(String v) {
        name = v;
    }

    public void setLocation(String v) {
        location = v;
    }

    public void setDescription(String v) {
        description = v;
    }

    public void setRating(double v) {
        rating = v;
    }

    public void setAmenities(String v) {
        amenities = v;
    }
}