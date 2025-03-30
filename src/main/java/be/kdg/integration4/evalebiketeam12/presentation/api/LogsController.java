package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.LogDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.LogMapper;
import be.kdg.integration4.evalebiketeam12.service.LogService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@PreAuthorize(" hasRole('ROLE_SUPERADMIN')")

public class LogsController {

    private final LogService logService;
    private final LogMapper logMapper;
    public LogsController(LogService logService, LogMapper logMapper) {
        this.logService = logService;
        this.logMapper = logMapper;
    }

    @GetMapping
    public ResponseEntity<List<LogDto>> getLogs() {
        var logs = logService.getLogs();
        if(logs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(
                logMapper.toLogDtoList(logs)
        );
    }
}
