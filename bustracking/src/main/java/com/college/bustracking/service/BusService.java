package com.college.bustracking.service;

import com.college.bustracking.model.Bus;
import com.college.bustracking.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    // Get all buses
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // Get active buses (ADDED METHOD)
    public List<Bus> getActiveBuses() {
        return busRepository.findByStatusIgnoreCase("active");
    }

    // Get bus by ID
    public Optional<Bus> getBusById(Integer id) {
        return busRepository.findById(id);
    }

    // Save new bus
    public Bus createBus(Bus bus) {
        return busRepository.save(bus);
    }

    // Update bus
    public Bus updateBus(Integer id, Bus updatedBus) {
        return busRepository.findById(id).map(bus -> {
            bus.setBusNumber(updatedBus.getBusNumber());
            bus.setCapacity(updatedBus.getCapacity());
            bus.setDriver(updatedBus.getDriver());
            bus.setRegistration(updatedBus.getRegistration());
            bus.setStatus(updatedBus.getStatus());
            return busRepository.save(bus);
        }).orElseThrow(() -> new RuntimeException("Bus not found with id " + id));
    }

    public  Bus getBusByNumber(String number){
        return busRepository.findByBusNumber(number).get();
    }

    // Delete bus
    public void deleteBus(Integer id) {
        busRepository.deleteById(id);
    }
}
