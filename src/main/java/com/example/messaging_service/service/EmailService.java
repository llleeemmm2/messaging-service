package com.example.messaging_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {
private final JavaMailSender mailSender;
    @Value("${spring.mail.username}") private String fromEmail;


    public void sendEmail(String address, String topic, String body){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(address);
        message.setSubject(topic);
        message.setText(body);
        mailSender.send(message);
        log.info("Email sent to {}, topic: {}", address, topic);
    }
}
