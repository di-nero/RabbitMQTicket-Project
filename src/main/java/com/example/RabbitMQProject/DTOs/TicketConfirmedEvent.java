package com.example.RabbitMQProject.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;


//this is the class that is sent to rabbitMq and it must implement serializable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketConfirmedEvent implements Serializable {

    private Long ticketId;
    private String eventName;
    private String userEmail;
    private LocalDateTime confirmedAt;
}
