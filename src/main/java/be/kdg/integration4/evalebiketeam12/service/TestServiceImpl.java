package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.repository.*;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import jakarta.transaction.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;
    private final TestResultRepository testResultRepository;
    private final BikeRepository bikeRepository;
    private final TestBenchRepository testBenchRepository;
    private final TechnicianRepository technicianRepository;

    public TestServiceImpl(TestRepository testRepository, TestResultRepository testResultRepository,
                           BikeRepository bikeRepository,
                           TestBenchRepository testBenchRepository,
                           TechnicianRepository technicianRepository) {
        this.testRepository = testRepository;
        this.testResultRepository = testResultRepository;
        this.bikeRepository = bikeRepository;
        this.testBenchRepository = testBenchRepository;
        this.technicianRepository = technicianRepository;
    }


    @Override
    public void saveTestResultsFromCsv(String testId, byte[] csvData) {
        Test test = testRepository.findById(testId).orElseThrow(() -> new RuntimeException("Test not found"));

        try (Reader reader = new InputStreamReader(new ByteArrayInputStream(csvData), StandardCharsets.UTF_8)) {
            CSVReader csvReader = new CSVReaderBuilder(reader).withSkipLines(1).build(); // Skip header
            List<String[]> rows = csvReader.readAll();

            for (String[] row : rows) {
                TestResult result = new TestResult();
                result.setTest(test);
                result.setTimestamp(LocalDateTime.parse(row[0]));
                result.setBatteryVoltage(Double.parseDouble(row[1]));
                result.setBatteryCurrent(Double.parseDouble(row[2]));
                result.setBatteryCapacity(Double.parseDouble(row[3]));
                result.setBatteryTemperatureCelsius(Double.parseDouble(row[4]));
                result.setChargeStatus(Boolean.parseBoolean(row[5]));
                result.setAssistanceLevel(Integer.parseInt(row[6]));
                result.setTorqueCrankNm(Double.parseDouble(row[7]));
                result.setBikeWheelSpeedKmh(Double.parseDouble(row[8]));
                result.setCadanceRpm(Integer.parseInt(row[9]));
                result.setEngineRpm(Integer.parseInt(row[10]));
                result.setEnginePowerWatt(Double.parseDouble(row[11]));
                result.setWheelPowerWatt(Double.parseDouble(row[12]));
                result.setRollTorque(Double.parseDouble(row[13]));
                result.setLoadcellN(Double.parseDouble(row[14]));
                result.setRolHz(Double.parseDouble(row[15]));
                result.setHorizontalInclination(Double.parseDouble(row[16]));
                result.setVerticalInclination(Double.parseDouble(row[17]));
                result.setLoadPower(Integer.parseInt(row[18]));
                result.setStatusPlug(Boolean.parseBoolean(row[19]));

                testResultRepository.save(result);
            }
        } catch (CsvException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveTest(String testId, Long bikeId, Long testBenchId, Long technicianId, BikeCondition condition, double horizontalRange, double verticalRange) {
        var test = new Test();
        test.setTestId(testId);
        test.setSavedAt(LocalDateTime.now());
        System.out.println("bench id sent to the save test:"+ testBenchId);;
        test.setBike(bikeRepository.findById(bikeId).orElseThrow(() -> new RuntimeException("Bike not found")));
        test.setTestBench(testBenchRepository.findById(testBenchId).orElseThrow(() -> new RuntimeException("Bench not found"))) ;
        test.setTechnician(technicianRepository.findById(technicianId).orElseThrow(() -> new RuntimeException("Technician not found")));
        test.setBikeCondition(condition);
        test.setHorizontalRange(horizontalRange);
        test.setVerticalRange(verticalRange);
        System.out.println(test.getBikeCondition().getBell());
        testRepository.save(test);
    }

    @Override
    public List<Test> getAllTests() {
        return switch(SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()){
            case "ROLE_SUPERADMIN" -> testRepository.findAllTestOverviews();
            case "ROLE_ADMIN","ROLE_TECHNICIAN" -> testRepository.findAllTestOverviewsByEmployeeEmail(SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_BIKEOWNER" -> testRepository.findAllTestOverviewsByOwnerEmail(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next());
        };
    }
    @Override
    @Transactional
    public Optional<Bike> getBikeWithModelAndOwnerByTestId(String testId) {
        return testRepository.findByTestIdWithBikeModelAndOwner(testId);

    }

    @Override
    public boolean isAuthorized(String testId) {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()){
            case "ROLE_SUPERADMIN" -> true;
            case "ROLE_ADMIN","ROLE_TECHNICIAN" -> testRepository.existsByIdAndEmployeeEmail(testId, SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_BIKEOWNER" -> testRepository.existsByIdAndBikeOwnerEmail(testId, SecurityContextHolder.getContext().getAuthentication().getName());
            default -> false;
        };
    }

    @Override
    public Optional<Test> getTest(String testId) {
        return testRepository.findByIdWithBike(testId);
    }

}