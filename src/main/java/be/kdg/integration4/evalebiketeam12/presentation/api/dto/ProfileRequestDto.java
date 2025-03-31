package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDateTime;

public record ProfileRequestDto(
        long id,
        long profileId,
        String firstName,
        String lastName,
        String email,
        LocalDateTime date
) {
}
