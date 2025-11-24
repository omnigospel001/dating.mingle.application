package com.dating.mingle.servicesimpl;

import com.dating.mingle.services.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EmailServiceImpl implements EmailService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;
    private final ObjectMapper mapper = new ObjectMapper();

    public EmailServiceImpl(KafkaTemplate<String, String> kafkaTemplate, @Value("${app.email-topic:emails}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void sendVerificationEmail(String userEmail, String token) {
        try {
            Map<String, String> payload = Map.of("to", userEmail, "subject", "Please verify your email", "body", "Click to verify: /api/auth/confirm?token=" + token);
            String json = mapper.writeValueAsString(payload);
            kafkaTemplate.send(topic, json);
        } catch (Exception ex) {
            throw new RuntimeException("Failed to publish email event", ex);
        }
    }

}

