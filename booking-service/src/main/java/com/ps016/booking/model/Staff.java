package com.ps016.booking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;
    String department;
    String phone;
    String status;

    public Staff() {
    }

    public Staff(Long id, String name, String department, String phone, String status) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.phone = phone;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }
}