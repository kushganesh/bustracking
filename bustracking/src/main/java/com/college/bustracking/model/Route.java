package com.college.bustracking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "routes")
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeId;

    @Column(nullable = false, length = 100)
    private String routeName;

    @ManyToOne
    @JoinColumn(name = "start_station_id")
    private Station startStation;

    @ManyToOne
    @JoinColumn(name = "end_station_id")
    private Station endStation;

    private double distance;

    private String frequency;

    @OneToMany(mappedBy = "route")
    @JsonIgnore
    private List<BusRouteMap> busRouteMaps;


    public Route() {
    }

    public Route(Long routeId, String routeName, Station startStation, Station endStation, double distance, String frequency, List<BusRouteMap> busRouteMaps) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.startStation = startStation;
        this.endStation = endStation;
        this.distance = distance;
        this.frequency = frequency;
        this.busRouteMaps = busRouteMaps;
    }

    public Long getRouteId() {
        return routeId;
    }

    public void setRouteId(Long routeId) {
        this.routeId = routeId;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public Station getStartStation() {
        return startStation;
    }

    public void setStartStation(Station startStation) {
        this.startStation = startStation;
    }

    public Station getEndStation() {
        return endStation;
    }

    public void setEndStation(Station endStation) {
        this.endStation = endStation;
    }

    public List<BusRouteMap> getBusRouteMaps() {
        return busRouteMaps;
    }

    public void setBusRouteMaps(List<BusRouteMap> busRouteMaps) {
        this.busRouteMaps = busRouteMaps;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        return "Route{" +
                "routeId=" + routeId +
                ", routeName='" + routeName + '\'' +
                ", startStation=" + startStation +
                ", endStation=" + endStation +
                ", distance=" + distance +
                ", frequency='" + frequency + '\'' +
                ", busRouteMaps=" + busRouteMaps +
                '}';
    }
}
