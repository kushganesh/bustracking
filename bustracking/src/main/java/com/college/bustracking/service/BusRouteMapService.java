package com.college.bustracking.service;

import com.college.bustracking.model.BusRouteMap;
import com.college.bustracking.repository.BusRouteMapRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusRouteMapService {
    private final BusRouteMapRepository repo;

    public BusRouteMapService(BusRouteMapRepository repo) {
        this.repo = repo;
    }

    public List<BusRouteMap> getAll() {
        return repo.findAll();
    }

    public BusRouteMap getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public BusRouteMap create(BusRouteMap b) {
        return repo.save(b);
    }

    public BusRouteMap update(Integer id, BusRouteMap b) {
        return repo.findById(id).map(map -> {
            map.setBus(b.getBus());
            map.setRoute(b.getRoute());
            map.setStation(b.getStation());
            map.setSequenceNo(b.getSequenceNo());
            return repo.save(map);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(map -> {
            repo.delete(map);
            return true;
        }).orElse(false);


    }
    public List<BusRouteMap> getByBusId(Long busId) {
        return repo.findByBusBusId(busId);
    }

}
