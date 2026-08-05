package com.college.bustracking.controller;

import com.college.bustracking.model.BusRouteMap;
import com.college.bustracking.service.BusRouteMapService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bus-route-maps")
public class BusRouteMapController {
    private final BusRouteMapService service;

    public BusRouteMapController(BusRouteMapService service) {
        this.service = service;
    }

    @GetMapping
    public List<BusRouteMap> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusRouteMap> getById(@PathVariable Integer id) {
        BusRouteMap b = service.getById(id);
        if (b == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(b);
    }

    @PostMapping
    public BusRouteMap create(@RequestBody BusRouteMap b) {
        return service.create(b);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusRouteMap> update(@PathVariable Integer id, @RequestBody BusRouteMap b) {
        BusRouteMap updated = service.update(id, b);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/bus/{busId}")
    public List<BusRouteMap> getByBusId(@PathVariable Long busId) {
        return service.getByBusId(busId);
    }

}
