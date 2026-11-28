package com.ps016.booking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "housekeeping_tasks")
public class HousekeepingTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Long roomId;
    String roomNumber;
    String task;
    String assignedTo;
    String status;
    LocalDateTime updatedAt;

    public HousekeepingTask() {
    }

    public HousekeepingTask(Long id, Long roomId, String roomNumber, String task,
                            String assignedTo, String status, LocalDateTime updatedAt) {
        this.id = id;
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.task = task;
        this.assignedTo = assignedTo;
        this.status = status;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getTask() {
        return task;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setStatus(String s) {
        status = s;
    }
}