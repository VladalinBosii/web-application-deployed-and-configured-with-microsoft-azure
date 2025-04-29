package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;
import be.kdg.integration4.evalebiketeam12.repository.LogRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LogServiceImpl implements LogService {
    private final LogRepository logRepository;
    private final ProfileRepository profileRepository;

    @Autowired
    public LogServiceImpl(LogRepository logRepository, ProfileRepository profileRepository) {
        this.logRepository = logRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    @Transactional
    public Optional<Log> save(String email, String action, String entity, Long entityId, Integer statusCode) {
        var profile = profileRepository.findByEmail(email);
        if (profile.isEmpty()) {
            return Optional.empty();
        }
        String message;
        if ("create".equals(action)) {
            message = action + "d " + entity;
        } else if ("error".equals(action)) {
            message = action + " " + entity;
        } else {
            message = action + " " + entity + " with ID " + entityId;
        }

        var log = new Log();
        log.setProfile(profile.orElse(null));
        log.setMessage(message);
        log.setTimestamp(LocalDateTime.now());
        log.setStatusCode(statusCode);
        return Optional.of(logRepository.save(log));
    }

    @Override
    public List<Log> getLogs() {
        return logRepository.findAllWithProfile();
    }
}
