package com.college.bustracking.kafka;

import com.college.bustracking.dto.BusLocationDTO;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class BusLocationProducer {

    private final NewTopic topic;
    private final KafkaTemplate<String, BusLocationDTO> kafkaTemplate;

    public BusLocationProducer(NewTopic topic, KafkaTemplate<String, BusLocationDTO> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendMessage(BusLocationDTO busLocationDTO) {
        Message<BusLocationDTO> message = MessageBuilder
                .withPayload(busLocationDTO)
                .setHeader(KafkaHeaders.TOPIC, topic.name())
                .build();
        kafkaTemplate.send(message);
    }
}
