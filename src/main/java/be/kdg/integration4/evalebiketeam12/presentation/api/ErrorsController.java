package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ErrorDto;
import be.kdg.integration4.evalebiketeam12.service.ErrorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/errors")
public class ErrorsController {

    private final ErrorService errorService;

    public ErrorsController(ErrorService errorService) {
        this.errorService = errorService;
    }

    @GetMapping
    public ResponseEntity<List<ErrorDto>> getErrorsForCurrentUser() {
        var errors = errorService.getAllErrorsForCurrentUser();
        if (errors.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(errors);
    }
}

