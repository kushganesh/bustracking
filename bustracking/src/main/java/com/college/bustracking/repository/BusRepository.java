package com.college.bustracking.repository;

import com.college.bustracking.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {
    Optional<Bus> findByBusNumber(String busNumber);

    long countByDriverId(Long driverId);

    List<Bus> findByStatusIgnoreCase(String active);


}
