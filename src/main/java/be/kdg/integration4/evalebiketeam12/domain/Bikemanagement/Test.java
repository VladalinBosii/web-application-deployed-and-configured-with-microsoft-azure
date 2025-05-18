package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Test {
    @Id
    private String testId;
    private LocalDateTime savedAt;
    @OneToMany(mappedBy = "test", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TestResult> results = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY)
    private Bike bike;
    @ManyToOne(fetch = FetchType.LAZY)
    private TestBench testBench;
    @ManyToOne(fetch = FetchType.LAZY)
    private Technician technician;
    @Embedded
    private BikeCondition bikeCondition;

    private double horizontalRange = 3.0; // default value
    private double verticalRange = 3.0; // default value

    public Double getEnginePowerMaxMeasured() {
        return results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getEnginePowerMaxPercentage() {
        return (Math.abs(getEnginePowerMaxMeasured()-bike.getBikeModel().getEnginePowerMax())/bike.getBikeModel().getEnginePowerMax())*100;
    }

    public Double getEngineTorqueMaxMeasured() {
        return results.stream()
                .mapToDouble(TestResult::getRollTorque)
                .max()
                .orElse(0.0);
    }

    public Double getEngineTorqueMaxPercentage() {

        return Math.abs((getEngineTorqueMaxMeasured()-bike.getBikeModel().getEngineTorque())/bike.getBikeModel().getEngineTorque())*100;
    }

    public Double getMaxSupportMeasured() {
        double maxPowerMeasured = results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
        return bike.getBikeModel().getMaxSupport() - (bike.getBikeModel().getMaxSupport()/maxPowerMeasured);
    }

    public Double getMaxSupportPercentage() {

        return Math.abs((getMaxSupportMeasured()-bike.getBikeModel().getMaxSupport())/bike.getBikeModel().getMaxSupport())*100;
    }

    public Double getMaxWheelPowerMeasured(){
        return results.stream()
                .mapToDouble(TestResult::getWheelPowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getMaxWheelPowerPercentage() {

        return Math.abs((getMaxWheelPowerMeasured()-bike.getBikeModel().getEnginePowerMax())/bike.getBikeModel().getEnginePowerMax())*100;
    }

    public int getScoreTestProcedures(){
        return (int) Math.round(100-((getEnginePowerMaxPercentage()+getEngineTorqueMaxPercentage()+getMaxSupportPercentage()+getMaxWheelPowerPercentage())/4));
    }

    public Double getContinuousLoad(){

        return results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getTemperatureRise(){
        Double maxT=results.stream().mapToDouble(TestResult::getBatteryTemperatureCelsius).max().orElse(0.0);
        Double minT=results.stream().mapToDouble(TestResult::getBatteryTemperatureCelsius).min().orElse(0.0);
        return maxT-minT;
    }

    public int getLoadScore(){
        return 0;
    }

    public Double getAvailableCapacity(){
        List<TestResult> sortedResults = results.stream()
                .sorted(Comparator.comparing(TestResult::getTimestamp))
                .toList();

        double availableCapacity = 0.0;
        for (int i = 1; i < sortedResults.size(); i++) {
            var prev = sortedResults.get(i - 1);
            var curr = sortedResults.get(i);

            double avgPower = (prev.getBatteryVoltage() * prev.getBatteryCurrent() +
                    curr.getBatteryVoltage() * curr.getBatteryCurrent()) / 2.0;

            Duration duration = Duration.between(prev.getTimestamp(), curr.getTimestamp());
            double durationHours = duration.toMillis() / 3600000.0;
            availableCapacity += avgPower * durationHours;
        }

        return availableCapacity;
    }

    public Double getBatteryHealth(){

        return getAvailableCapacity()/bike.getAccuCapacity();
    }

    public int getBatteryScore(){

        return (int) Math.round(getBatteryHealth());
    }

    public String getAxles(){
        double maxHorizontalInclination = results.stream()
                .mapToDouble(TestResult::getHorizontalInclination)
                .max()
                .orElse(0.0);

        double minHorizontalInclination = results.stream()
                .mapToDouble(TestResult::getHorizontalInclination)
                .min()
                .orElse(0.0);

        if((maxHorizontalInclination-minHorizontalInclination)>horizontalRange){
            return "Bad";
        }
        else return "Good";
    }

    public String getTrapsas(){
        double maxVerticalInclination = results.stream()
                .mapToDouble(TestResult::getVerticalInclination)
                .max()
                .orElse(0.0);

        double minVerticalInclination = results.stream()
                .mapToDouble(TestResult::getVerticalInclination)
                .min()
                .orElse(0.0);

        if((maxVerticalInclination-minVerticalInclination)>verticalRange){
            return "Bad";
        }
        else return "Good";
    }

    public int getBearingsHealthScore(){
        return 0;
    }

}

