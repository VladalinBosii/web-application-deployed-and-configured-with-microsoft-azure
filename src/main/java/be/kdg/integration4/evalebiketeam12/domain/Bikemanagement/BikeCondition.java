package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.FunctionalCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class BikeCondition {

    private VisualCondition tires;
    private VisualCondition bell;
    private VisualCondition cranks;
    private VisualCondition elWiring;
    private VisualCondition frame;
    private VisualCondition handles;
    private VisualCondition chain;
    private VisualCondition pedals;
    private VisualCondition reflectors;
    private VisualCondition breakPads;
    private VisualCondition breakLevers;
    private VisualCondition breakCables;
    private VisualCondition breakDisks;
    private VisualCondition gearCables;
    private VisualCondition mudguards;
    private VisualCondition stem;
    private VisualCondition rearGear;
    private VisualCondition frontGear;
    private VisualCondition rimsAndSpokes;
    private VisualCondition rearSuspension;
    private VisualCondition frontSuspension;
    private VisualCondition saddle;

    private FunctionalCondition rearLights;
    private FunctionalCondition rearBreak;
    private FunctionalCondition derailleurGears;
    private FunctionalCondition display;
    private FunctionalCondition gsmHolder;
    private FunctionalCondition hubGear;
    private FunctionalCondition headLights;
    private FunctionalCondition frontBreak;
    private FunctionalCondition saddleSuspension;

    private String comment;
}
