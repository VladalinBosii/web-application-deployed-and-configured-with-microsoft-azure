package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Errors.SoftwareError;
import be.kdg.integration4.evalebiketeam12.domain.Errors.TestBenchError;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ErrorDto;
import be.kdg.integration4.evalebiketeam12.repository.SoftwareErrorRepository;
import be.kdg.integration4.evalebiketeam12.repository.TestBenchErrorRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ErrorServiceImpl implements ErrorService {
    private final TestBenchErrorRepository testBenchErrorRepository;
    private final SoftwareErrorRepository softwareErrorRepository;

    public ErrorServiceImpl(TestBenchErrorRepository testBenchErrorRepository,
                            SoftwareErrorRepository softwareErrorRepository) {
        this.testBenchErrorRepository = testBenchErrorRepository;
        this.softwareErrorRepository = softwareErrorRepository;
    }

    @Override
    public List<ErrorDto> getAllErrorsForCurrentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        String role = authentication.getAuthorities().iterator().next().getAuthority();

        List<ErrorDto> errorDtos = new ArrayList<>();

        if ("ROLE_SUPERADMIN".equals(role)) {
            // SuperAdmin sees all errors
            testBenchErrorRepository.findAll().forEach(tbe -> errorDtos.add(toDto(tbe)));
            softwareErrorRepository.findAll().forEach(se -> errorDtos.add(toDto(se)));
        } else if ("ROLE_ADMIN".equals(role)) {
            // Admin sees only errors related to their bike shop
            testBenchErrorRepository.findByAdminEmail(email).forEach(tbe -> errorDtos.add(toDto(tbe)));
            softwareErrorRepository.findByAdminEmail(email).forEach(se -> errorDtos.add(toDto(se)));
        }

        return errorDtos;
    }

    private ErrorDto toDto(TestBenchError error) {
        return new ErrorDto(
                error.getId(),
                "TestBenchError",
                error.getErrorCode().name(),
                error.getMessage(),
                error.getTimestamp()
        );
    }

    private ErrorDto toDto(SoftwareError error) {
        return new ErrorDto(
                error.getId(),
                "SoftwareError",
                error.getErrorCode().name(),
                error.getMessage(),
                error.getTimestamp()
        );
    }
}



