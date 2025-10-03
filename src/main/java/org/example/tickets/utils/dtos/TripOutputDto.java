package org.example.tickets.utils.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class TripOutputDto {
    private String origin;
    private String destination;
    private Date departureDate;
    private Date arrivalDate;
    private String status;
}
