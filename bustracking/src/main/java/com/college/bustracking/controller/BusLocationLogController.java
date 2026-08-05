package com.college.bustracking.controller;

import com.college.bustracking.dto.BusLocationDTO;
import com.college.bustracking.kafka.BusLocationProducer;
import com.college.bustracking.service.BusLocationLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bus-location-logs")
public class BusLocationLogController {

    private final BusLocationLogService service;
    private final BusLocationProducer busLocationProducer;

    public BusLocationLogController(BusLocationLogService service, BusLocationProducer busLocationProducer) {
        this.service = service;
        this.busLocationProducer = busLocationProducer;
    }

    @GetMapping
    public List<BusLocationDTO> getAll() {
        return service.getAllDTOs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusLocationDTO> getById(@PathVariable Integer id) {
        BusLocationDTO dto = service.getAllDTOs().stream()
                .filter(log -> log.getId() == id)
                .findFirst()
                .orElse(null);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody BusLocationDTO dto) {
        // Implement create logic as needed
        return ResponseEntity.ok("Create not implemented");
    }

    @GetMapping("/latest/{busId}")
    public List<BusLocationDTO> getLatestLogs(@PathVariable Integer busId) {
        return service.getLatestLogsDTOForBus(busId);
    }

    @PostMapping("/send")
    public String sendBusLocation(@RequestBody BusLocationDTO locationDTO) {
        busLocationProducer.sendMessage(locationDTO);
        return "✅ Bus location sent to Kafka!";
    }
}
