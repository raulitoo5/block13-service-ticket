package org.example.tickets.utils.mapper;

import org.example.tickets.ticket.domain.Ticket;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.ticket.infraestructure.controller.dto.input.UpdateTicketDto;
import org.example.tickets.ticket.infraestructure.controller.dto.output.TicketOutputDto;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface GlobalMapper {
    Ticket CreateTicketDtoToTicket(CreateTicketDto createTicketDto);
    Ticket UpdateTicketDtoToTicket(CreateTicketDto createTicketDto);
    Ticket TicketOutputDtoToTicket(TicketOutputDto ticketOutputDto);

    CreateTicketDto TicketToCreateTicketDto(Ticket ticket);
    UpdateTicketDto TicketToUpdateTicketDto(Ticket ticket);
    TicketOutputDto TicketToTicketOutputDto(Ticket ticket);
}
