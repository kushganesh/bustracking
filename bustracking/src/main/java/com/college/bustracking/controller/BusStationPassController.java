package com.college.bustracking.controller;

import com.college.bustracking.model.BusStationPass;
import com.college.bustracking.service.BusStationPassService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bus-station-passes")
public class BusStationPassController {
    private final BusStationPassService service;

    public BusStationPassController(BusStationPassService service) {
        this.service = service;
    }

    @GetMapping
    public List<BusStationPass> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusStationPass> getById(@PathVariable Long id) {
        BusStationPass pass = service.getById(id);
        if (pass == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(pass);
    }

    @PostMapping
    public BusStationPass create(@RequestBody BusStationPass pass) {
        return service.create(pass);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusStationPass> update(@PathVariable Long id, @RequestBody BusStationPass pass) {
        BusStationPass updated = service.update(id, pass);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
