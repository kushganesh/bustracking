package com.college.bustracking.service;

import com.college.bustracking.model.Trip;
import com.college.bustracking.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {
    private final TripRepository repo;

    public TripService(TripRepository repo) {
        this.repo = repo;
    }

    public List<Trip> getAll() {
        return repo.findAll();
    }

    public Trip getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Trip create(Trip t) {
        return repo.save(t);
    }

    public Trip update(Integer id, Trip t) {
        return repo.findById(id).map(trip -> {
            trip.setBus(t.getBus());
            trip.setRoute(t.getRoute());
            trip.setStartTime(t.getStartTime());
            trip.setEndTime(t.getEndTime());
            trip.setStatus(t.getStatus());
            trip.setDirection(t.getDirection());
            return repo.save(trip);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(trip -> {
            repo.delete(trip);
            return true;
        }).orElse(false);
    }

    public List<Trip> getAllActiveBus(){
        return repo.findAllActiveTrips();
    }

}
