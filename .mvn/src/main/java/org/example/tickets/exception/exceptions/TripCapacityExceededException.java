package org.example.tickets.exception.exceptions;

public class TripCapacityExceededException extends RuntimeException {
    public TripCapacityExceededException(String message) {
        super(message);
    }
}
