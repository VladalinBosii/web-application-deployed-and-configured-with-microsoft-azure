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
    @Column(nullable = false)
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
        double initialSOC = sortedResults.getFirst().getBatteryCapacity();
        double finalSOC = sortedResults.getLast().getBatteryCapacity();

        if (initialSOC == 100.0 && finalSOC == 0.0) {
            long durationHours = Duration.between(
                    sortedResults.getFirst().getTimestamp(),
                    sortedResults.getLast().getTimestamp()
            ).toHours();

            double averagePower = sortedResults.stream()
                    .mapToDouble(tr -> tr.getBatteryVoltage() * tr.getBatteryCurrent())
                    .average()
                    .orElse(0.0);

            return averagePower * durationHours;
        }

        double totalEnergy = 0.0;

        for (int i = 1; i < sortedResults.size(); i++) {
            TestResult prev = sortedResults.get(i - 1);
            TestResult curr = sortedResults.get(i);

            // Convert current from mA to A if necessary
            double currentPrev = prev.getBatteryCurrent();
            double currentCurr = curr.getBatteryCurrent();

            // Calculate time difference in HOURS
            double deltaHours = Duration.between(prev.getTimestamp(), curr.getTimestamp()).toSeconds() / 3600.0;

            // Calculate power (W = V * A)
            double powerPrev = prev.getBatteryVoltage() * currentPrev;
            double powerCurr = curr.getBatteryVoltage() * currentCurr;

            // Only consider discharge periods (negative power)
            if (powerPrev < 0 && powerCurr < 0) {
                double avgPower = (Math.abs(powerPrev) + Math.abs(powerCurr)) / 2.0;
                totalEnergy += avgPower * deltaHours;
            }
        }
            return totalEnergy;
    }

    public Double getBatteryHealth(){

        return getAvailableCapacity()/bike.getAccuCapacity();
    }

    public int getBatteryScore(){

        return (int) Math.round(getBatteryHealth());
    }

    public String getAxles(){
        return "";
    }

    public String getTrapsas(){
        return "";
    }

    public int getBearingsHealthScore(){
        return 0;
    }

}

