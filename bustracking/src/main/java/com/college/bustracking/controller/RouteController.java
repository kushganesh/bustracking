package com.college.bustracking.controller;

import com.college.bustracking.model.Route;
import com.college.bustracking.service.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/routes")
public class RouteController {
    private final RouteService service;

    public RouteController(RouteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Route> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Route> getById(@PathVariable Integer id) {
        Route r = service.getById(id);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @PostMapping
    public Route create(@RequestBody Route r) {
        return service.create(r);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Route> update(@PathVariable Integer id, @RequestBody Route r) {
        Route updated = service.update(id, r);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
