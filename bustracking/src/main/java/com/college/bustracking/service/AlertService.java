package com.college.bustracking.service;

import com.college.bustracking.model.Alert;
import com.college.bustracking.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {
    private final AlertRepository repo;

    public AlertService(AlertRepository repo) {
        this.repo = repo;
    }

    public List<Alert> getAll() {
        return repo.findAll();
    }

    public Alert getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Alert create(Alert a) {
        return repo.save(a);
    }

    public Alert update(Integer id, Alert a) {
        return repo.findById(id).map(alert -> {
            alert.setTrip(a.getTrip());
            alert.setBus(a.getBus());
            alert.setAlertType(a.getAlertType());
            alert.setMessage(a.getMessage());
            alert.setTimestamp(a.getTimestamp());
            return repo.save(alert);
        }).orElse(null);
    }

    public boolean delete(Integer id) {
        return repo.findById(id).map(alert -> {
            repo.delete(alert);
            return true;
        }).orElse(false);
    }
}
