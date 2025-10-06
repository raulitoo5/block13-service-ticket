package org.example.tickets.ticket.application;

import lombok.extern.slf4j.Slf4j;
import org.example.tickets.exception.CustomError;
import org.example.tickets.exception.exceptions.DuplicateTicketException;
import org.example.tickets.exception.exceptions.EntityNotFound;
import org.example.tickets.exception.exceptions.TripCapacityExceededException;
import org.example.tickets.ticket.domain.Ticket;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.ticket.infraestructure.repository.TicketsRepository;
import org.example.tickets.utils.Messages;
import org.example.tickets.utils.dtos.ClientOutputDto;
import org.example.tickets.utils.dtos.TripOutputDto;
import org.example.tickets.utils.mapper.GlobalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private GlobalMapper globalMapper;
    @Autowired
    private ServiceManagement serviceManagement;
    @Autowired
    private TicketsRepository ticketsRepository;

    @Override
    @Transactional
    public CreateTicketDto save(Long idTrip, Long idClient) {
        ClientOutputDto clientOutputDto = serviceManagement.getClientById(idClient);
        TripOutputDto tripOutputDto = serviceManagement.getTripById(idTrip);

        System.out.println("el cliente es: " + clientOutputDto);
        System.out.println("el viaje es: " + tripOutputDto);



        // I put this check the first because it means that if exists a row with this data in tickets database
        // it means that also it will exists a travel with this data in the intermediate table (idClient, idTrip)
        // in the first microservice
        if(ticketsRepository.existsByPassengerIdAndArrivalDateAndTripDestinationAndTripOrigin(idClient,
                tripOutputDto.getArrivalDate(), tripOutputDto.getDestination(), tripOutputDto.getOrigin())){
            System.out.println("los datos ya existene n eadf");
            throw new DuplicateTicketException(Messages.DUPLICATE_TICKET);
        }

        try{
            serviceManagement.addClient(idTrip, idClient);
        } catch (EntityNotFound ex){
            // I can throw this exception here because my project includes an ErrorHandler class.
            throw new EntityNotFound(ex.getMessage());
            // If I didn’t have the ErrorHandler, I could handle the exception directly here instead.
            // return new ResponseEntity<>(CustomError.builder().httpCode(404).message(ex.getMessage()).build(), HttpStatus.NOT_FOUND);
        } catch (TripCapacityExceededException ex){
            throw new TripCapacityExceededException(ex.getMessage());
        }

        CreateTicketDto ticket = CreateTicketDto.builder()
                .passengerId(idClient)
                .passengerName(clientOutputDto.getName())
                .passengerEmail(clientOutputDto.getEmail())
                .tripOrigin(tripOutputDto.getOrigin())
                .tripDestination(tripOutputDto.getDestination())
                .departureDate(tripOutputDto.getDepartureDate())
                .arrivalDate(tripOutputDto.getArrivalDate())
                .build();

        System.out.println("The ticket object is: " + ticket);

        Ticket create = globalMapper.CreateTicketDtoToTicket(ticket);
        System.out.println("The ticket object after mapping is: " + create);

        try {
            ticketsRepository.save(create);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return ticket;
    }
}
