package org.example.tickets.ticket.application;

import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;

public interface TicketService {
    CreateTicketDto save(Long idTrip, Long idClient);
}
