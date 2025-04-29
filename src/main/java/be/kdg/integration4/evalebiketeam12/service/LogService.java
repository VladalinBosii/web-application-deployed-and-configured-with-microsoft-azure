package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;

import java.util.List;
import java.util.Optional;

public interface LogService {
    Optional<Log> save(String email, String action, String entity, Long entityId, Integer statusCode);
    List<Log> getLogs();
}
