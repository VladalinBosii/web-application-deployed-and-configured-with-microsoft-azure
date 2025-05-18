package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

    public record TestDetailsDTO(
            long bikeId,
            String testType,
            String testBench,
            BikeConditionDto bikeCondition,
            double horizontalRange,
            double verticalRange
    ) {}