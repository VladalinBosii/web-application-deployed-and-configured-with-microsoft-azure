package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDateTime;

public record ErrorDto(
        long id,
        String type,
        String errorCode,
        String message,
        LocalDateTime timestamp
) {}

