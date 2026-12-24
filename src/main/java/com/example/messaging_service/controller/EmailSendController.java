package com.example.messaging_service.controller;

import com.example.messaging_service.dto.request.SendEmailRequest;
import com.example.messaging_service.facade.EmailFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/emails")
public class EmailSendController {
    private final EmailFacade emailFacade;

    @PostMapping
    public void sendEmail(@RequestBody SendEmailRequest request){
        emailFacade.sendEmail(request);
    }
}
