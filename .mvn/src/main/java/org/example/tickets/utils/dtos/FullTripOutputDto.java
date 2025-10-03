package org.example.tickets.utils.dtos;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FullTripOutputDto {
    private String origin;
    private String destination;
    private Date departureDate;
    private Date arrivalDate;
    private String status;
    private List<ClientOutputDto> passengers;
}
