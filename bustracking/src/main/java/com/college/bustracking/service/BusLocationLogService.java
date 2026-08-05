package com.college.bustracking.service;

import com.college.bustracking.dto.BusLocationDTO;
import com.college.bustracking.model.BusLocationLog;
import com.college.bustracking.repository.BusLocationLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusLocationLogService {
    private final BusLocationLogRepository repo;

    public BusLocationLogService(BusLocationLogRepository repo) {
        this.repo = repo;
    }

    // Old entity return methods - optional
    public List<BusLocationLog> getAll() {
        return repo.findAll();
    }

    public BusLocationLog getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public BusLocationLog create(BusLocationLog log) {
        return repo.save(log);
    }

    public BusLocationLog update(Integer id, BusLocationLog log) {
        return repo.findById(id).map(l -> {
            l.setBus(log.getBus());
            l.setTrip(log.getTrip());
            l.setLatitude(log.getLatitude());
            l.setLongitude(log.getLongitude());
            l.setSpeed(log.getSpeed());
            l.setTimestamp(log.getTimestamp());
            return repo.save(l);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(l -> {
            repo.delete(l);
            return true;
        }).orElse(false);
    }

    // New DTO Mapping methods for frontend
    public List<BusLocationDTO> getAllDTOs() {
        List<BusLocationLog> logs = repo.findAll();
        return logs.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<BusLocationDTO> getLatestLogsDTOForBus(Integer busId) {
//        List<BusLocationLog> logs = repo.findTop2ByBus_BusIdOrderByTimestampDesc(busId);
//        return logs.stream().map(this::toDTO).collect(Collectors.toList());
        List<BusLocationLog> logs = repo.findTop2ByBus_BusIdOrderByIdDesc(busId);
        return logs.stream().map(this::toDTO).collect(Collectors.toList());



    }

    private BusLocationDTO toDTO(BusLocationLog log) {
        BusLocationDTO dto = new BusLocationDTO();
        dto.setId(log.getId());
        dto.setBusId(log.getBus().getBusId());
        dto.setBusNumber(log.getBus().getBusNumber());
        dto.setTripId(log.getTrip().getTripId());
        dto.setLatitude(log.getLatitude().doubleValue());
        dto.setLongitude(log.getLongitude().doubleValue());
        dto.setSpeed(log.getSpeed().doubleValue());
        dto.setTimestamp(log.getTimestamp());
        return dto;
    }
}
