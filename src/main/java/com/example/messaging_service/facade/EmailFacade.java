package com.example.messaging_service.facade;

import com.example.messaging_service.dto.request.SendEmailRequest;
import com.example.messaging_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailFacade {
    private final EmailService emailService;

    @Value("${app.allowed-services}")
    private List<String> allowedServices;

    public void sendEmail(String serviceName, SendEmailRequest request) {
        if (!allowedServices.contains(serviceName)) {
            log.warn("Blocked request from unknown service: {}", serviceName);
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Service is not allowed");
        }
        log.info("Received email request from service: {}", serviceName);
        emailService.sendEmail(request.address(), request.topic(), request.body());
    }
}

