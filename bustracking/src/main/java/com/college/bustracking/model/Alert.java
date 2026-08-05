package com.college.bustracking.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer alertId;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @Column(length = 20)
    private String alertType; // DELAY / BREAKDOWN / TRAFFIC

    @Column(columnDefinition = "TEXT")
    private String message;

    private LocalDateTime timestamp;

    public Alert() {
    }

    ;

    public Alert(Integer alertId, Trip trip, Bus bus, String alertType, String message, LocalDateTime timestamp) {
        this.alertId = alertId;
        this.trip = trip;
        this.bus = bus;
        this.alertType = alertType;
        this.message = message;
        this.timestamp = timestamp;
    }

    public Integer getAlertId() {
        return alertId;
    }

    public void setAlertId(Integer alertId) {
        this.alertId = alertId;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }

    public String getAlertType() {
        return alertType;
    }

    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}