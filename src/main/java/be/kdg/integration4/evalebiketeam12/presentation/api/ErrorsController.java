package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ErrorDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.Errormapper;
import be.kdg.integration4.evalebiketeam12.service.ErrorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/errors")
@PreAuthorize(" hasAnyRole('ROLE_SUPERADMIN', 'ROLE_ADMIN')")
public class ErrorsController {

    private final ErrorService errorService;
    private final Errormapper errormapper;

    public ErrorsController(ErrorService errorService, Errormapper errormapper) {
        this.errorService = errorService;
        this.errormapper = errormapper;
    }

    @GetMapping
    public ResponseEntity<List<ErrorDto>> getErrorsForCurrentUser() {
        var errors = errorService.getAllErrorsForCurrentUser();
        if (errors.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(errormapper.toErrorDtoList(errors));
        }
    }
}

