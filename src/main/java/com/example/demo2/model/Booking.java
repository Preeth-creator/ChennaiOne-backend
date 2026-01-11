package com.example.demo2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transport_type", nullable = false)
    private String transportType;

    @Column(nullable = false)
    private int amount;

    // ✅ Constructors
    public Booking() {}

    public Booking(String transportType, int amount) {
        this.transportType = transportType;
        this.amount = amount;
    }

    // ✅ Getters & Setters
    public Long getId() {
        return id;
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
