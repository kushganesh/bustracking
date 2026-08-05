package com.college.bustracking.kafka;

import com.college.bustracking.dto.BusLocationDTO;
import com.college.bustracking.model.*;
import com.college.bustracking.repository.*;
import com.college.bustracking.service.LiveUpdateService;
import com.college.bustracking.util.ETAUtils;
import com.college.bustracking.util.GeoUtils;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BusLocationConsumer {

    private final BusLocationLogRepository busLocationLogRepository;
    private final BusRepository busRepository;
    private final TripRepository tripRepository;
    private final StationRepository stationRepository;
    private final BusStationPassRepository busStationPassRepository;
    private final BusRouteMapRepository busRouteMapRepository;
    private final LiveUpdateService liveUpdateService;

    private static final double STATION_RADIUS_METERS = 100.0;

    public BusLocationConsumer(
            BusLocationLogRepository busLocationLogRepository,
            BusRepository busRepository,
            TripRepository tripRepository,
            StationRepository stationRepository,
            BusStationPassRepository busStationPassRepository,
            BusRouteMapRepository busRouteMapRepository,
            LiveUpdateService liveUpdateService
    ) {
        this.busLocationLogRepository = busLocationLogRepository;
        this.busRepository = busRepository;
        this.tripRepository = tripRepository;
        this.stationRepository = stationRepository;
        this.busStationPassRepository = busStationPassRepository;
        this.busRouteMapRepository = busRouteMapRepository;
        this.liveUpdateService = liveUpdateService;
    }

    @KafkaListener(topics = "bus-location-updates", groupId = "bus-tracking-group",
            containerFactory = "busLocationKafkaListenerFactory")
    public void consumeMessage(BusLocationDTO dto) {
        Bus bus = busRepository.findByBusNumber(dto.getBusNumber()).orElse(null);
        Trip trip = tripRepository.findById(dto.getTripId()).orElse(null);

        if (bus == null || trip == null) return;

        // ✅ Save log
        BusLocationLog log = new BusLocationLog();
        log.setBus(bus);
        log.setTrip(trip);
        log.setLatitude(BigDecimal.valueOf(dto.getLatitude()));
        log.setLongitude(BigDecimal.valueOf(dto.getLongitude()));
        log.setSpeed(BigDecimal.valueOf(dto.getSpeed()));
        log.setTimestamp(dto.getTimestamp());
        busLocationLogRepository.save(log);

        processBusLocation(bus, trip, dto);
    }

    private void processBusLocation(Bus bus, Trip trip, BusLocationDTO dto) {
        double currentLat = dto.getLatitude();
        double currentLon = dto.getLongitude();
        double speed = dto.getSpeed();

        Station currentStation = findNearbyStation(currentLat, currentLon);

        if (currentStation != null) {
            if (!busStationPassRepository.existsByBusAndStationAndTrip(bus, currentStation, trip)) {
                BusStationPass pass = new BusStationPass();
                pass.setBus(bus);
                pass.setTrip(trip);
                pass.setStation(currentStation);
                pass.setArrivalTime(LocalDateTime.now());
                busStationPassRepository.save(pass);
            }

            Station nextStation = findNextStation(trip.getRoute().getRouteId(), currentStation.getStationId());
            if (nextStation != null) {
                double distance = GeoUtils.distance(currentLat, currentLon,
                        nextStation.getLatitude().doubleValue(), nextStation.getLongitude().doubleValue());
                long etaSec = ETAUtils.calculateETA(distance, speed);
                liveUpdateService.sendLiveUpdate(bus, currentStation, nextStation, distance, ETAUtils.formatETA(etaSec));
            }

        } else {
            Station nextStation = findClosestUpcomingStation(trip.getRoute().getRouteId(), currentLat, currentLon);
            if (nextStation != null) {
                double distance = GeoUtils.distance(currentLat, currentLon,
                        nextStation.getLatitude().doubleValue(), nextStation.getLongitude().doubleValue());
                long etaSec = ETAUtils.calculateETA(distance, speed);
                liveUpdateService.sendLiveUpdate(bus, null, nextStation, distance, ETAUtils.formatETA(etaSec));
            }
        }
    }

    private Station findNearbyStation(double lat, double lon) {
        return stationRepository.findAll().stream()
                .filter(s -> GeoUtils.distance(lat, lon,
                        s.getLatitude().doubleValue(),
                        s.getLongitude().doubleValue()) <= STATION_RADIUS_METERS)
                .findFirst()
                .orElse(null);
    }

    private Station findNextStation(Long routeId, Long currentStationId) {
        // Get all mappings for the current station
        List<BusRouteMap> mappings =
                busRouteMapRepository.findByRouteRouteIdAndStationStationId(routeId, currentStationId);

        if (mappings.isEmpty()) return null;

        int nextSeq = mappings.get(0).getSequenceNo() + 1;

        // ✅ Fetch multiple results safely
        List<BusRouteMap> nextMappings =
                busRouteMapRepository.findByRouteRouteIdAndSequenceNo(routeId, nextSeq);

        if (nextMappings.isEmpty()) return null;

        if (nextMappings.size() > 1) {
            System.out.println("⚠️ Multiple next stations found for route " + routeId +
                    " and seq " + nextSeq + ", picking first one.");
        }

        return nextMappings.get(0).getStation();
    }


    private Station findClosestUpcomingStation(Long routeId, double lat, double lon) {
        return busRouteMapRepository.findByRouteRouteIdOrderBySequenceNo(routeId).stream()
                .map(BusRouteMap::getStation)
                .min((s1, s2) -> Double.compare(
                        GeoUtils.distance(lat, lon, s1.getLatitude().doubleValue(), s1.getLongitude().doubleValue()),
                        GeoUtils.distance(lat, lon, s2.getLatitude().doubleValue(), s2.getLongitude().doubleValue())
                ))
                .orElse(null);
    }
}
