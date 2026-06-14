package com.example.RabbitMQProject.Controller;

import com.example.RabbitMQProject.DTOs.TicketRequest;
import com.example.RabbitMQProject.Entity.Ticket;
import com.example.RabbitMQProject.Service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @PostMapping
    public ResponseEntity<Ticket> confirmTicket(@RequestBody @Valid TicketRequest request){
        Ticket ticket = ticketService.confirmTicket(request);
        return ResponseEntity.ok(ticket);
    }

}
