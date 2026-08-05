package com.college.bustracking.repository;

import com.college.bustracking.model.Bus;
import com.college.bustracking.model.BusStationPass;
import com.college.bustracking.model.Station;
import com.college.bustracking.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusStationPassRepository extends JpaRepository<BusStationPass,Long> {
    boolean existsByBusAndStationAndTrip(Bus bus, Station station, Trip trip);
}
