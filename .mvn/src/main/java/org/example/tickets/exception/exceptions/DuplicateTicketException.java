package org.example.tickets.exception.exceptions;

public class DuplicateTicketException extends RuntimeException
{
    public DuplicateTicketException(String message) {
        super(message);
    }
}
