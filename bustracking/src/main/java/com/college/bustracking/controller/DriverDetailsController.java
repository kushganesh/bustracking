package com.college.bustracking.controller;

import com.college.bustracking.model.DriverDetails;
import com.college.bustracking.service.DriverDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/drivers")
public class DriverDetailsController {

    @Autowired
    private DriverDetailsService driverDetailsService;

    @GetMapping
    public List<DriverDetails> getAllDrivers() {
        return driverDetailsService.getAllDrivers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverDetails> getDriverById(@PathVariable Long id) {
        return driverDetailsService.getDriverById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DriverDetails> createDriver(@RequestBody DriverDetails driver) {
        DriverDetails savedDriver = driverDetailsService.createDriver(driver);
        return ResponseEntity.ok(savedDriver);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverDetails> updateDriver(@PathVariable Long id, @RequestBody DriverDetails driver) {
        DriverDetails updatedDriver = driverDetailsService.updateDriver(id, driver);
        return ResponseEntity.ok(updatedDriver);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDriver(@PathVariable Long id) {
        String result = driverDetailsService.deleteDriver(id);

        if (result.startsWith("Cannot delete driver")) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }
}
