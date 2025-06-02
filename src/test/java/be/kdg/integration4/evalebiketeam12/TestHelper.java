package be.kdg.integration4.evalebiketeam12;
// ============================================================================
// Fixed TestHelper with Proper Cleanup Order
// ============================================================================

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.*;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.*;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.*;
import be.kdg.integration4.evalebiketeam12.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class TestHelper {
    @Autowired
    private BikeShopRepository bikeShopRepository;
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private TechnicianRepository technicianRepository;
    @Autowired
    private BikeOwnerRepository bikeOwnerRepository;
    @Autowired
    private BikeModelRepository bikeModelRepository;
    @Autowired
    private BikeRepository bikeRepository;
    @Autowired
    private TestBenchRepository testBenchRepository;
    @Autowired
    private TestRepository testRepository;
    @Autowired
    private TestResultRepository testResultRepository;
    @Autowired
    private ProfileRequestRepository profileRequestRepository;

    public BikeShop createBikeShop(String name, String city, String country) {
        var bikeShop = new BikeShop();
        bikeShop.setName(name);
        bikeShop.setCity(city);
        bikeShop.setCountry(country);
        return bikeShopRepository.save(bikeShop);
    }

    public Admin createAdmin(String email, String firstName, String lastName, String password) {
        var admin = new Admin();
        admin.setEmail(email);
        admin.setFirstName(firstName);
        admin.setLastName(lastName);
        admin.setPassword(password);
        return adminRepository.save(admin);
    }

    public Technician createTechnician(String email, String firstName, String lastName, String password) {
        var technician = new Technician();
        technician.setEmail(email);
        technician.setFirstName(firstName);
        technician.setLastName(lastName);
        technician.setPassword(password);
        return technicianRepository.save(technician);
    }

    public BikeOwner createBikeOwner(String email, String firstName, String lastName, String password) {
        var bikeOwner = new BikeOwner();
        bikeOwner.setEmail(email);
        bikeOwner.setFirstName(firstName);
        bikeOwner.setLastName(lastName);
        bikeOwner.setPassword(password);
        return bikeOwnerRepository.save(bikeOwner);
    }

    public BikeModel createBikeModel(String brand, String type, Size size, String gearType,
                                     String engineType, Powertrain powertrain, double maxSupport,
                                     double enginePowerMax, double enginePowerNominal, double engineTorque) {
        var bikeModel = new BikeModel();
        bikeModel.setBrand(brand);
        bikeModel.setType(type);
        bikeModel.setBikeSize(size);
        bikeModel.setGearType(gearType);
        bikeModel.setEngineType(engineType);
        bikeModel.setPowertrain(powertrain);
        bikeModel.setMaxSupport(maxSupport);
        bikeModel.setEnginePowerMax(enginePowerMax);
        bikeModel.setEnginePowerNominal(enginePowerNominal);
        bikeModel.setEngineTorque(engineTorque);
        return bikeModelRepository.save(bikeModel);
    }

    public Bike createBike(String chassisNumber, LocalDate productionDate, double mileage,
                           double accuCapacity, BikeModel bikeModel, BikeOwner owner) {
        var bike = new Bike();
        bike.setChassisNumber(chassisNumber);
        bike.setProductionDate(productionDate);
        bike.setMileage(mileage);
        bike.setAccuCapacity(accuCapacity);
        bike.setBikeModel(bikeModel);
        bike.setOwner(owner);
        return bikeRepository.save(bike);
    }

    public TestBench createTestBench(BikeShop bikeShop, LocalDate productionDate, long version) {
        var testBench = new TestBench();
        testBench.setBikeShop(bikeShop);
        testBench.setProductionDate(productionDate);
        testBench.setVersion(version);
        return testBenchRepository.save(testBench);
    }

    public Test createTest(String testId, Bike bike, TestBench testBench, Technician technician,
                           BikeCondition condition, double horizontalRange, double verticalRange) {
        var test = new Test();
        test.setTestId(testId);
        test.setSavedAt(LocalDateTime.now());
        test.setBike(bike);
        test.setTestBench(testBench);
        test.setTechnician(technician);
        test.setBikeCondition(condition);
        test.setHorizontalRange(horizontalRange);
        test.setVerticalRange(verticalRange);
        return testRepository.save(test);
    }

    public TestResult createTestResult(Test test, LocalDateTime timestamp, double batteryVoltage,
                                       double batteryCurrent, double enginePowerWatt, double wheelPowerWatt) {
        var testResult = new TestResult();
        testResult.setTest(test);
        testResult.setTimestamp(timestamp);
        testResult.setBatteryVoltage(batteryVoltage);
        testResult.setBatteryCurrent(batteryCurrent);
        testResult.setEnginePowerWatt(enginePowerWatt);
        testResult.setWheelPowerWatt(wheelPowerWatt);
        testResult.setBatteryCapacity(100.0);
        testResult.setBatteryTemperatureCelsius(25.0);
        testResult.setChargeStatus(true);
        testResult.setAssistanceLevel(3);
        testResult.setTorqueCrankNm(50.0);
        testResult.setBikeWheelSpeedKmh(25.0);
        testResult.setCadanceRpm(80);
        testResult.setEngineRpm(1500);
        testResult.setRollTorque(45.0);
        testResult.setLoadcellN(200.0);
        testResult.setRolHz(50.0);
        testResult.setHorizontalInclination(0.5);
        testResult.setVerticalInclination(1.0);
        testResult.setLoadPower(250);
        testResult.setStatusPlug(true);
        return testResultRepository.save(testResult);
    }

    public BikeCondition createBikeCondition() {
        var condition = new BikeCondition();
        condition.setTires(VisualCondition.GOOD);
        condition.setBell(VisualCondition.VERY_GOOD);
        condition.setCranks(VisualCondition.NEUTRAL);
        condition.setElWiring(VisualCondition.GOOD);
        condition.setFrame(VisualCondition.VERY_GOOD);
        condition.setHandles(VisualCondition.GOOD);
        condition.setChain(VisualCondition.NEUTRAL);
        condition.setPedals(VisualCondition.GOOD);
        condition.setReflectors(VisualCondition.VERY_GOOD);
        condition.setBreakPads(VisualCondition.BAD);
        condition.setBreakLevers(VisualCondition.GOOD);
        condition.setBreakCables(VisualCondition.NEUTRAL);
        condition.setBreakDisks(VisualCondition.GOOD);
        condition.setGearCables(VisualCondition.VERY_GOOD);
        condition.setMudguards(VisualCondition.NEUTRAL);
        condition.setStem(VisualCondition.GOOD);
        condition.setRearGear(VisualCondition.VERY_GOOD);
        condition.setFrontGear(VisualCondition.GOOD);
        condition.setRimsAndSpokes(VisualCondition.NEUTRAL);
        condition.setRearSuspension(VisualCondition.NOT_APPLICABLE);
        condition.setFrontSuspension(VisualCondition.GOOD);
        condition.setSaddle(VisualCondition.VERY_GOOD);
        condition.setRearLights(FunctionalCondition.WORKING);
        condition.setRearBreak(FunctionalCondition.WORKING);
        condition.setDerailleurGears(FunctionalCondition.WORKING);
        condition.setDisplay(FunctionalCondition.WORKING);
        condition.setGsmHolder(FunctionalCondition.NOT_APPLICABLE);
        condition.setHubGear(FunctionalCondition.NOT_APPLICABLE);
        condition.setHeadLights(FunctionalCondition.WORKING);
        condition.setFrontBreak(FunctionalCondition.WORKING);
        condition.setSaddleSuspension(FunctionalCondition.NOT_APPLICABLE);
        condition.setComment("Test bike condition comment");
        return condition;
    }

    public ProfileRequest createProfileRequest(Profile profile, LocalDateTime requestDate) {
        var profileRequest = new ProfileRequest();
        profileRequest.setProfile(profile);
        profileRequest.setRequestDate(requestDate);
        return profileRequestRepository.save(profileRequest);
    }

    public void cleanUp() {
        // Delete in correct order to avoid foreign key constraint violations
        testResultRepository.deleteAll();
        testRepository.deleteAll();
        testBenchRepository.deleteAll();
        bikeRepository.deleteAll();
        bikeModelRepository.deleteAll();
        profileRequestRepository.deleteAll();

        // Remove associations first, then delete profiles
        try {
            // Clear many-to-many relationships
            var admins = adminRepository.findAll();
            admins.forEach(admin -> {
                admin.getBikeShops().clear();
                adminRepository.save(admin);
            });

            var technicians = technicianRepository.findAll();
            technicians.forEach(technician -> {
                technician.getBikeShops().clear();
                technicianRepository.save(technician);
            });

            var bikeOwners = bikeOwnerRepository.findAll();
            bikeOwners.forEach(bikeOwner -> {
                bikeOwner.getBikeShops().clear();
                bikeOwnerRepository.save(bikeOwner);
            });

            // Now delete profiles
            technicianRepository.deleteAll();
            adminRepository.deleteAll();
            bikeOwnerRepository.deleteAll();
            bikeShopRepository.deleteAll();
        } catch (Exception e) {
            // If there are still constraint issues, try again
            try {
                technicianRepository.deleteAll();
                adminRepository.deleteAll();
                bikeOwnerRepository.deleteAll();
                bikeShopRepository.deleteAll();
            } catch (Exception ignored) {
                // Ignore cleanup failures in tests
            }
        }
    }
}

