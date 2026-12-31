package com.example.messaging_service.controller;

import com.example.messaging_service.dto.request.SendEmailRequest;
import com.example.messaging_service.facade.EmailFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/emails")
public class EmailSendController {
    private final EmailFacade emailFacade;

    @PostMapping
    public void sendEmail(@RequestHeader("X-Service-Name") String serviceName, @RequestBody SendEmailRequest request){
        emailFacade.sendEmail(serviceName, request);
    }
}
