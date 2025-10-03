package org.example.tickets.exception;

import org.example.tickets.exception.exceptions.DuplicateTicketException;
import org.example.tickets.exception.exceptions.EntityNotFound;
import org.example.tickets.exception.exceptions.TripCapacityExceededException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ErrorHandler {
    @ExceptionHandler(EntityNotFound.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(EntityNotFound ex) {
        return new ResponseEntity<>(CustomError.builder().httpCode(404).message(ex.getMessage()).build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TripCapacityExceededException.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(TripCapacityExceededException ex) {
        return new ResponseEntity<>(CustomError.builder().httpCode(409).message(ex.getMessage()).build(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DuplicateTicketException.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(DuplicateTicketException ex) {
        return new ResponseEntity<>(CustomError.builder().httpCode(409).message(ex.getMessage()).build(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleException(Exception ex){
        return new ResponseEntity<>(CustomError.builder().httpCode(500).message(ex.getMessage()).build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
