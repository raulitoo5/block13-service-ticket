package org.example.tickets.ticket.infraestructure.repository;

import org.example.tickets.ticket.domain.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface TicketsRepository extends JpaRepository<Ticket, Long> {
    boolean existsByPassengerIdAndArrivalDateAndTripDestinationAndTripOrigin(Long passengerId, Date arrivalDate, String tripDestination, String tripOrigin);
}
