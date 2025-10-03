package org.example.tickets.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.example.tickets.exception.exceptions.DuplicateTicketException;
import org.example.tickets.exception.exceptions.EntityNotFound;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;

// I need to do this because if I don’t, when an exception is thrown by the remote service,
// instead of returning a CustomError as usual, it will just return a raw message (mensaje sin formato).
// This file acts as an interceptor to handle error responses from another microservice.

@Slf4j
public class CustomErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder customErrorDecoder = new Default();
    private final ObjectMapper mapper;

    public CustomErrorDecoder() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule()); // Registramos el módulo
    }

    @Override
    public Exception decode(String methodKey, Response response) {
        CustomError message = null;
        try (InputStream bodyIs = response.body()
                .asInputStream()) {
            message = mapper.readValue(bodyIs, CustomError.class);
        } catch (IOException e) {
            return new Exception(e.getMessage());
        }
        switch (response.status()) {
            case 400:
                return new BadRequestException(message.getMessage());
            case 404:
                return new EntityNotFound(message.getMessage());
            case 409:
                return new DuplicateTicketException(message.getMessage());
            default:
                return customErrorDecoder.decode(methodKey, response);
        }
    }
}
