package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDateTime;

public record LogDto (
        long id,
        String email,
        String message,
        LocalDateTime timestamp,
        Integer statusCode
){
}
