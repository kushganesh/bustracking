package com.college.bustracking.controller;

import com.college.bustracking.model.Trip;
import com.college.bustracking.service.TripService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/trips")
public class TripController {
    private final TripService service;

    public TripController(TripService service) {
        this.service = service;
    }

    @GetMapping
    public List<Trip> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trip> getById(@PathVariable Integer id) {
        Trip t = service.getById(id);
        if (t == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(t);
    }

    @PostMapping
    public Trip create(@RequestBody Trip t) {
        return service.create(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trip> update(@PathVariable Integer id, @RequestBody Trip t) {
        Trip updated = service.update(id, t);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/active")
    public ResponseEntity<List<Trip>> getActive() {
        List<Trip> t = service.getAllActiveBus();
        return ResponseEntity.ok(t);
    }


}

