package com.college.bustracking.controller;

import com.college.bustracking.dto.BusLocationDTO;
import com.college.bustracking.kafka.BusLocationProducer;
import com.college.bustracking.model.Bus;
import com.college.bustracking.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusService busService;
    private final BusLocationProducer busLocationProducer;

    public BusController(BusLocationProducer busLocationProducer) {
        this.busLocationProducer = busLocationProducer;
    }


    // Get all buses
    @GetMapping
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    // Get active buses
    @GetMapping("/active")
    public List<Bus> getActiveBuses() {
        return busService.getActiveBuses(); // implement this in service
    }

    // Get bus by ID
    @GetMapping("/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Integer id) {
        return busService.getBusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create new bus
    @PostMapping
    public Bus createBus(@RequestBody Bus bus) {
        return busService.createBus(bus);
    }

    // Update bus
    @PutMapping("/{id}")
    public Bus updateBus(@PathVariable Integer id, @RequestBody Bus bus) {
        return busService.updateBus(id, bus);
    }

    @GetMapping("bus-number/{busNumber}")
    public  Bus getBusByBusNumber(@PathVariable String busNumber){
        return busService.getBusByNumber(busNumber);
    }


    // Delete bus
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBus(@PathVariable Integer id) {
        busService.deleteBus(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bus-location-logs/send")
    public String sendBusLocation(@RequestBody BusLocationDTO locationDTO) {
        System.out.printf("location ---"+ locationDTO
        );
        busLocationProducer.sendMessage(locationDTO);
        return "✅ Bus location sent to Kafka!";
    }
}
