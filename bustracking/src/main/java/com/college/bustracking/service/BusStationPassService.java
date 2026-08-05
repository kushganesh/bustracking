package com.college.bustracking.service;


import com.college.bustracking.model.BusStationPass;
import com.college.bustracking.repository.BusStationPassRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusStationPassService {
    private final BusStationPassRepository repo;

    public BusStationPassService(BusStationPassRepository repo) {
        this.repo = repo;
    }

    public List<BusStationPass> getAll() {
        return repo.findAll();
    }

    public BusStationPass getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public BusStationPass create(BusStationPass b) {
        return repo.save(b);
    }

    public BusStationPass update(Long id, BusStationPass b) {
        return repo.findById(id).map(pass -> {
            pass.setTrip(b.getTrip());
            pass.setBus(b.getBus());
            pass.setStation(b.getStation());
            pass.setArrivalTime(b.getArrivalTime());
            pass.setDepartureTime(b.getDepartureTime());
            return repo.save(pass);
        }).orElse(null);
    }

    public boolean delete(Long id) {
        return repo.findById(id).map(pass -> {
            repo.delete(pass);
            return true;
        }).orElse(false);
    }
}
