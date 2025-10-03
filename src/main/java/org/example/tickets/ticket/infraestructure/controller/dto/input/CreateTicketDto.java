package org.example.tickets.ticket.infraestructure.controller.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class CreateTicketDto {

    @NotNull(message = "El id del pasajero no puede ser nulo")
    private Long passengerId;

    @NotBlank
    private String passengerName;

    @Email
    @NotBlank
    private String passengerEmail;

    @NotBlank
    private String tripOrigin;

    @NotBlank
    private String tripDestination;

    @NotNull
    @FutureOrPresent
    private Date departureDate;

    @NotNull
    @FutureOrPresent
    private Date arrivalDate;
}
