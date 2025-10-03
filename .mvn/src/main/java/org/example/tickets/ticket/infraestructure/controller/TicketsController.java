package org.example.tickets.ticket.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.tickets.ticket.application.TicketServiceImpl;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constans.TICKET_BASE_URL)
public class TicketsController {

    @Autowired
    private TicketServiceImpl ticketService;

    @PostMapping(Constans.TICKET_CREATE_URL)
    public ResponseEntity<CreateTicketDto> saveTicket(@PathVariable Long idTrip, @PathVariable Long idClient){
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.save(idTrip,idClient));
    }

}
