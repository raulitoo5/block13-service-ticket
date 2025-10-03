package org.example.tickets.ticket.application;

import org.example.tickets.utils.dtos.ClientOutputDto;
import org.example.tickets.utils.dtos.FullTripOutputDto;
import org.example.tickets.utils.dtos.TripOutputDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(url="http://microservice1:8082/", name = "tickets-service")
public interface ServiceManagement {
    @GetMapping("/clients/{id}")
    ClientOutputDto getClientById(@PathVariable Long id);

    @GetMapping("/trips/{id}")
    TripOutputDto getTripById(@PathVariable Long id);

    @PostMapping("/trips/addClient/{idTrip}")
    FullTripOutputDto addClient(@PathVariable Long idTrip,@RequestParam Long idClient);
}
