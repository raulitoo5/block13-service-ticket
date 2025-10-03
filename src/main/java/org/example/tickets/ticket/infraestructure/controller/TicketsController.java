package org.example.tickets.ticket.infraestructure.controller;

import org.example.tickets.ticket.application.TicketService;
import org.example.tickets.ticket.application.TicketServiceImpl;
import org.example.tickets.ticket.domain.Ticket;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.utils.Constans;
import org.example.tickets.utils.dtos.ClientOutputDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.TICKET_BASE_URL)
public class TicketsController {

    @Autowired
    private TicketServiceImpl ticketService;

    @PostMapping(Constans.TICKET_CREATE_URL)
    public ResponseEntity<CreateTicketDto> saveTicket(@PathVariable Long idTrip, @PathVariable Long idClient){
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.save(idTrip,idClient));
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientOutputDto> getClientById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(ticketService.getClientById(id));
    }

    @GetMapping("/t")
    public ResponseEntity<List<Ticket>> getAllTickets(){
        System.out.println("djfñajfañjhf");
        return ResponseEntity.status(HttpStatus.OK).body(ticketService.getAllTickets());
    }

}
