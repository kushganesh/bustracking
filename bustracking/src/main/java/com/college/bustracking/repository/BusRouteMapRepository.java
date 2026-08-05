package com.college.bustracking.repository;

import com.college.bustracking.model.BusRouteMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusRouteMapRepository extends JpaRepository<BusRouteMap, Integer> {

    // 🔹 Route ke sabhi stations sequence ke order me
    List<BusRouteMap> findByRouteRouteIdOrderBySequenceNo(Long routeId);

    // 🔹 Route + Station ke combination se mapping
    List<BusRouteMap> findByRouteRouteIdAndStationStationId(Long routeId, Long stationId);

    // 🔹 Route ke sequence number se ek station nikalne ke liye
    List<BusRouteMap> findByRouteRouteIdAndSequenceNo(Long routeId, int sequenceNo);

    // 🔹 Bus ke hisab se sabhi mapped stations lane ke liye
    List<BusRouteMap> findByBusBusId(Long busId);
}
