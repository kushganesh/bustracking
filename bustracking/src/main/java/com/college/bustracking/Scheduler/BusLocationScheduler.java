package com.college.bustracking.Scheduler;




import com.college.bustracking.dto.BusLocationDTO;
import com.college.bustracking.kafka.BusLocationProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Random;

@Component
public class BusLocationScheduler {

    @Autowired
    private BusLocationProducer busLocationProducer;

    Random random = new Random();

    // Vijay Nagar → Bhawarkua dummy coordinates path
    double[][] routePoints = {
            {22.7485, 75.8960}, // Vijay Nagar
            {22.7445, 75.8895}, // Scheme 54
            {22.7392, 75.8831}, // Palasia
            {22.7265, 75.8770}, // Geeta Bhawan
            {22.7204, 75.8651}, // Bhawarkua
    };

    int index = 0;

//        @Scheduled(fixedRate = 2000)
    public void sendDummyLocation() {

        double lat = routePoints[index][0];
        double lon = routePoints[index][1];

        BusLocationDTO dto = new BusLocationDTO();

        dto.setBusNumber("BUS-101");
        dto.setLatitude(lat + randomOffset());
        dto.setLongitude(lon + randomOffset());
        dto.setSpeed((double) (20 + random.nextInt(30))); // random 20–50 km/h
        dto.setTimestamp(LocalDateTime.now());
        dto.setTripId(1);


        busLocationProducer.sendMessage(dto);

        System.out.println("✅ Dummy Location Sent: " + dto);

        index = (index + 1) % routePoints.length;
    }

    private double randomOffset() {
        return (random.nextDouble() - 0.5) / 1000; // small GPS variation
    }
}