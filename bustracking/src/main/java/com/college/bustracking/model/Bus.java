package com.college.bustracking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer busId;

    @Column(nullable = false, unique = true, length = 50)
    private String busNumber;

    private Integer capacity;

    private String status;

    private String registration;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private DriverDetails driver; // REMOVED @JsonManagedReference

    @OneToMany(mappedBy = "bus")
    @JsonIgnore
    private List<Trip> trips;

    @OneToMany(mappedBy = "bus")
    @JsonIgnore
    private List<BusLocationLog> locationLogs;

    public Bus() {
    }

    public Bus(Integer busId, String busNumber, Integer capacity, DriverDetails driver, List<Trip> trips, List<BusLocationLog> locationLogs, String status, String registration) {
        this.busId = busId;
        this.busNumber = busNumber;
        this.capacity = capacity;
        this.driver = driver;
        this.trips = trips;
        this.locationLogs = locationLogs;
        this.status = status;
        this.registration = registration;
    }

    public Integer getBusId() {
        return busId;
    }

    public void setBusId(Integer busId) {
        this.busId = busId;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public DriverDetails getDriver() {
        return driver;
    }

    public void setDriver(DriverDetails driver) {
        this.driver = driver;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public List<BusLocationLog> getLocationLogs() {
        return locationLogs;
    }

    public void setLocationLogs(List<BusLocationLog> locationLogs) {
        this.locationLogs = locationLogs;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }
}
