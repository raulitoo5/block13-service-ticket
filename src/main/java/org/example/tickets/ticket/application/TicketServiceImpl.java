package org.example.tickets.ticket.application;

import lombok.extern.slf4j.Slf4j;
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

        // I put this check the first because it means that if exists a row with this data in tickets database
        // it means that also it will exists a travel with this data in the intermediate table (idClient, idTrip)
        // in the first microservice
        if(ticketsRepository.existsByPassengerIdAndArrivalDateAndTripDestinationAndTripOrigin(idClient,
                tripOutputDto.getArrivalDate(), tripOutputDto.getDestination(), tripOutputDto.getOrigin())){
            throw new DuplicateTicketException(Messages.DUPLICATE_TICKET);
        }

        try{
            serviceManagement.addClient(idTrip, idClient);
        } catch (EntityNotFound ex){
            throw new EntityNotFound(ex.getMessage());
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

        ticketsRepository.save(globalMapper.CreateTicketDtoToTicket(ticket));

        return ticket;
    }

    @Override
    public ClientOutputDto getClientById(Long id){
        ClientOutputDto clientOutputDto = serviceManagement.getClientById(id);

        return clientOutputDto;
    }

    @Override
    public List<Ticket> getAllTickets() {
        System.out.println("hñafñddhaf");
        try{
            System.out.println("hjoladjfalsñfd");
            List<Ticket> tickets = ticketsRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
            return ticketsRepository.findAll();
    }


}
