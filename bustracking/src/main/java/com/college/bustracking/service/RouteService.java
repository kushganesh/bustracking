package com.college.bustracking.service;


import com.college.bustracking.model.Route;
import com.college.bustracking.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteService {
    private final RouteRepository repo;

    public RouteService(RouteRepository repo) {
        this.repo = repo;
    }

    public List<Route> getAll() {
        return repo.findAll();
    }

    public Route getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Route create(Route r) {
        return repo.save(r);
    }

    public Route update(Integer id, Route r) {
        return repo.findById(id).map(route -> {
            route.setRouteName(r.getRouteName());
            route.setStartStation(r.getStartStation());
            route.setEndStation(r.getEndStation());
            return repo.save(route);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(route -> {
            repo.delete(route);
            return true;
        }).orElse(false);
    }
}
