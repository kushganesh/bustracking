package com.college.bustracking.service;


import com.college.bustracking.model.Bus;
import com.college.bustracking.model.Station;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LiveUpdateService {

    private final SimpMessagingTemplate messagingTemplate;

    public LiveUpdateService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendLiveUpdate(Bus bus, Station currentStation, Station nextStation, double distance, String etaFormatted) {

        Map<String, Object> payload = new HashMap<>();
        payload.put("busNumber", bus.getBusNumber());
        payload.put("currentStation", currentStation != null ? currentStation.getStationName() : "Between Stations");
        payload.put("nextStation", nextStation != null ? nextStation.getStationName() : "End of Route");
        payload.put("distanceToNext", String.format("%.1f m", distance));
        payload.put("eta", etaFormatted);

        messagingTemplate.convertAndSend("/topic/bus-tracking", payload);
    }
}
