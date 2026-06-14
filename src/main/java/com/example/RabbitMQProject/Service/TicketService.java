package com.example.RabbitMQProject.Service;

import com.example.RabbitMQProject.DTOs.TicketConfirmedEvent;
import com.example.RabbitMQProject.DTOs.TicketRequest;
import com.example.RabbitMQProject.Entity.Ticket;
import com.example.RabbitMQProject.Entity.TicketStatus;
import com.example.RabbitMQProject.Config.RabbitMQConfig;
import com.example.RabbitMQProject.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Slf4j
@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Transactional
    public Ticket confirmTicket(TicketRequest request){

        //create and save the ticket
        Ticket ticket = Ticket.builder()
                .eventName(request.getEventName())
                .eventEmail(request.getUserEmail())
                .Status(TicketStatus.CONFIRMED)
                .createdAt(LocalDateTime.now())
                .build();
        Ticket savedTicket = ticketRepository.save(ticket);
        log.info("Ticket Confirmed: id={} , event={} , email={}" , savedTicket.getId() , savedTicket.getEventName() , savedTicket.getEventEmail());

        //explain service
        //this will be published
        TicketConfirmedEvent event = TicketConfirmedEvent.builder()
                .ticketId(savedTicket.getId())
                .eventName(savedTicket.getEventName())
                .userEmail(savedTicket.getEventEmail())
                .confirmedAt(savedTicket.getCreatedAt())
                .build();

        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE , RabbitMQConfig.ROUTING_KEY , event);
        log.info("Published TicketConfirmedEvent for ticket={}" , savedTicket.getId());

        return savedTicket;
    }
}
