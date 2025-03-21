package be.kdg.integration4.evalebiketeam12.service;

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
    public List<Error> getAllErrorsForCurrentUser() {
        List<Error> errors=new ArrayList<>();
        switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> {
                errors.addAll((List<Error>) (List<?>) softwareErrorRepository.findAll());
                errors.addAll((List<Error>) (List<?>) testBenchErrorRepository.findAll());
            }
            case "ROLE_ADMIN" -> {
                errors.addAll((List<Error>) (List<?>) softwareErrorRepository.findByAdminEmail(SecurityContextHolder.getContext().getAuthentication().getName()));
                errors.addAll((List<Error>) (List<?>) testBenchErrorRepository.findByAdminEmail(SecurityContextHolder.getContext().getAuthentication().getName()));
            }
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
        return errors;
    }
}



