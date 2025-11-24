package com.dating.mingle.controllers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    private final JavaMailSender mailSender;
    private final ObjectMapper mapper = new ObjectMapper();

    public EmailConsumer(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @KafkaListener(topics = "${app.email-topic:emails}", groupId = "email-group")
    public void listen(String message) {
        try {
            JsonNode json = mapper.readTree(message);
            String to = json.get("to").asText();
            String subject = json.get("subject").asText();
            String body = json.get("body").asText();

            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);
            mailSender.send(mail);
        } catch (Exception ex) {
            // log and swallow - in prod consider DLQ
            ex.printStackTrace();
        }
    }
}

