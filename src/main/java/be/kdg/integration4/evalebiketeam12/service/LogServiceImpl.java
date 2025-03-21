package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;
import be.kdg.integration4.evalebiketeam12.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LogServiceImpl implements LogService {
    private final LogRepository logRepository;

    @Autowired
    public LogServiceImpl(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @Override
    public Optional<Log> save(Log log) {
        return Optional.of(logRepository.save(log));
    }

    @Override
    public List<Log> getLogs() {
        return logRepository.findAllWithProfile();
    }
}
