package com.example.messaging_service.dto.request;

public record SendEmailRequest(String address,
                             String topic,
                             String body) {
}
