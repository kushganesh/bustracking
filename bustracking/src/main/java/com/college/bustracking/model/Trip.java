package com.college.bustracking.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tripId;

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route;

    @Column(nullable = false)
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @Column(length = 20)
    private String status; // SCHEDULED / RUNNING / COMPLETED / CANCELLED

    @Column(length = 10)
    private String direction; // FORWARD / RETURN

    @OneToMany(mappedBy = "trip")
    private List<BusLocationLog> locationLogs;

    @OneToMany(mappedBy = "trip")
    private List<BusStationPass> stationPasses;

    @OneToMany(mappedBy = "trip")
    private List<Alert> alerts;


    public Trip() {
    }

    public Trip(Integer tripId, Bus bus, Route route, LocalDateTime startTime, LocalDateTime endTime, String status, String direction, List<BusLocationLog> locationLogs, List<BusStationPass> stationPasses, List<Alert> alerts) {
        this.tripId = tripId;
        this.bus = bus;
        this.route = route;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.direction = direction;
        this.locationLogs = locationLogs;
        this.stationPasses = stationPasses;
        this.alerts = alerts;
    }

    public Integer getTripId() {
        return tripId;
    }

    public void setTripId(Integer tripId) {
        this.tripId = tripId;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public List<BusLocationLog> getLocationLogs() {
        return locationLogs;
    }

    public void setLocationLogs(List<BusLocationLog> locationLogs) {
        this.locationLogs = locationLogs;
    }

    public List<BusStationPass> getStationPasses() {
        return stationPasses;
    }

    public void setStationPasses(List<BusStationPass> stationPasses) {
        this.stationPasses = stationPasses;
    }

    public List<Alert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<Alert> alerts) {
        this.alerts = alerts;
    }
}