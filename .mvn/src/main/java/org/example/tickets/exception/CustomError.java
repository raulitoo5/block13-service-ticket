package org.example.tickets.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomError
{
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
    private int httpCode;
    private String message;
}
