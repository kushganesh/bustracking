package com.college.bustracking.repository;

import com.college.bustracking.model.BusLocationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusLocationLogRepository extends JpaRepository<BusLocationLog, Integer> {
    List<BusLocationLog> findTop2ByBus_BusIdOrderByTimestampDesc(Integer busId);

    List<BusLocationLog> findTop2ByBus_BusIdOrderByIdDesc(Integer busId);

}
