package com.college.bustracking.service;


import com.college.bustracking.model.Station;
import com.college.bustracking.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationService {
    private final StationRepository repo;

    public StationService(StationRepository repo) {
        this.repo = repo;
    }

    public List<Station> getAll() {
        return repo.findAll();
    }

    public Station getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Station create(Station s) {
        System.out.println(s);
        return repo.save(s);
    }

    public Station update(Integer id, Station s) {
        return repo.findById(id).map(st -> {
            st.setStationName(s.getStationName());
            st.setLatitude(s.getLatitude());
            st.setLongitude(s.getLongitude());
            st.setCode(s.getCode());
            st.setAddress(s.getAddress());
            return repo.save(st);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(st -> {
            repo.delete(st);
            return true;
        }).orElse(false);
    }
}
