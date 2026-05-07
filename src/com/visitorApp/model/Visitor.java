package com.visitorApp.model;

import java.time.LocalDateTime;

public class Visitor {

    private int id;
    private LocalDateTime timestamp;
    private String name;
    private String phone;
    private String purpose;

    public Visitor(int id, LocalDateTime timestamp, String name,
                   String phone, String purpose) {

        this.id = id;
        this.timestamp = timestamp;
        this.name = name;
        this.phone = phone;
        this.purpose = purpose;
    }

    public int getId() {

        return id;
    }

    public LocalDateTime getTimestamp() {

        return timestamp;
    }

    public String getName() {

        return name;
    }

    public String getPhone() {

        return phone;
    }

    public String getPurpose() {

        return purpose;
    }
}