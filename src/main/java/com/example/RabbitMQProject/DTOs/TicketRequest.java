package com.example.RabbitMQProject.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TicketRequest {
    @NotBlank(message = "event name is required")
    private String eventName;

    @NotBlank(message = "user email is required")
    @Email(message = "must be a valid email")
    private String userEmail;
}
