package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.FunctionalCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;

public record BikeConditionDto(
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

        FunctionalCondition rearLights,
        FunctionalCondition rearBreak,
        FunctionalCondition derailleurGears,
        FunctionalCondition display,
        FunctionalCondition gsmHolder,
        FunctionalCondition hubGear,
        FunctionalCondition headLights,
        FunctionalCondition frontBreak,
        FunctionalCondition saddleSuspension,

        String comment
) {
}
