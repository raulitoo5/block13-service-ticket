package org.example.tickets.ticket.application;

import org.example.tickets.ticket.domain.Ticket;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.utils.dtos.ClientOutputDto;

import java.util.List;

public interface TicketService {
    CreateTicketDto save(Long idTrip, Long idClient);
    ClientOutputDto getClientById(Long id);
    List<Ticket> getAllTickets();
}
