package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

public interface CsvService {
    byte[] getCsvFromTestId(String testId);
    Optional<Test> getTestFromCsv(MultipartFile file) throws Exception;
}
