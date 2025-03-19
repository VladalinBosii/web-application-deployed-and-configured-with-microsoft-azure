package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ErrorDto;

import java.util.List;

public interface ErrorService {
    List<ErrorDto> getAllErrorsForCurrentUser();
}

