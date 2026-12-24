package com.example.messaging_service.facade;

import com.example.messaging_service.dto.request.SendEmailRequest;
import com.example.messaging_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailFacade {
    private final EmailService emailService;


    public void sendEmail(SendEmailRequest request) {
        emailService.sendEmail(request.address(),
                request.topic(),
                request.body());
    }
}
