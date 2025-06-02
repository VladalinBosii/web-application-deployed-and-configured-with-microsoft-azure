package be.kdg.integration4.evalebiketeam12.presentation.api.dto;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.FunctionalCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;
import jakarta.persistence.*;
import java.time.LocalDate;


public record ReportDto(

        long id,

        //bike
        String chassisNumber,
        LocalDate productionDate,
        double mileage,
        double accuCapacity,

        //model
        String brand,
        String type,
        Size bikeSize,
        String gearType,
        String engineType,
        Powertrain powertrain,
        double maxSupport,
        double enginePowerMax,
        double enginePowerNominal,
        double engineTorque,

        //bike condition (visual)
        VisualCondition tires,
        VisualCondition bell,
        VisualCondition cranks,
        VisualCondition elWiring,
        VisualCondition frame,
        VisualCondition handles,
        VisualCondition chain,
        VisualCondition pedals,
        VisualCondition reflectors,
        VisualCondition breakPads,
        VisualCondition breakLevers,
        VisualCondition breakCables,
        VisualCondition breakDisks,
        VisualCondition gearCables,
        VisualCondition mudguards,
        VisualCondition stem,
        VisualCondition rearGear,
        VisualCondition frontGear,
        VisualCondition rimsAndSpokes,
        VisualCondition rearSuspension,
        VisualCondition frontSuspension,
        VisualCondition saddle,

        //bike condition (functional)
        FunctionalCondition rearLights,
        FunctionalCondition rearBreak,
        FunctionalCondition derailleurGears,
        FunctionalCondition display,
        FunctionalCondition gsmHolder,
        FunctionalCondition hubGear,
        FunctionalCondition headLights,
        FunctionalCondition frontBreak,
        FunctionalCondition saddleSuspension,

        //comment
        String comment,

        //testResults
        //oversee of test procedures
        double enginePowerMaxMeasured,
        double enginePowerMaxPercentage,
        double engineTorqueMaxMeasured,
        double engineTorqueMaxPercentage,
        double maxSupportMeasured,
        double maxSupportPercentage,
        double maxWheelPowerMeasured,
        double maxWheelPowerPercentage,
        int scoreTestProcedures,

        //nominal load values
        double continuousLoad,
        double temperatureRise,
        int loadScore,

        //battery health
        double availableCapacity,
        double batteryHealth,
        int batteryScore,

        //bearings health
        String axles,
        String trapsas,
        int bearingsHealthScore,

        //TestResultSummaryDto generalInfo,
        //List<TestMeasurementDto> measurements

        double horizontalRange,
        double verticalRange

) { }


