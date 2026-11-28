package com.ps016.booking.model;

import jakarta.persistence.*;

@Entity
@Table(name="fnb_items")
public class FnbItem {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;

    String name;
    double price;
    String category;
    String status;

    public FnbItem() {
    }

    public FnbItem(Long id, String name, double price, String category, String status) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }
}