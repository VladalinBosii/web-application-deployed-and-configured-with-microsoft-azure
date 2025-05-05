package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.FunctionalCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class BikeCondition {

    @Enumerated(EnumType.STRING)
    private VisualCondition tires;
    @Enumerated(EnumType.STRING)
    private VisualCondition bell;
    @Enumerated(EnumType.STRING)
    private VisualCondition cranks;
    @Enumerated(EnumType.STRING)
    private VisualCondition elWiring;
    @Enumerated(EnumType.STRING)
    private VisualCondition frame;
    @Enumerated(EnumType.STRING)
    private VisualCondition handles;
    @Enumerated(EnumType.STRING)
    private VisualCondition chain;
    @Enumerated(EnumType.STRING)
    private VisualCondition pedals;
    @Enumerated(EnumType.STRING)
    private VisualCondition reflectors;
    @Enumerated(EnumType.STRING)
    private VisualCondition breakPads;
    @Enumerated(EnumType.STRING)
    private VisualCondition breakLevers;
    @Enumerated(EnumType.STRING)
    private VisualCondition breakCables;
    @Enumerated(EnumType.STRING)
    private VisualCondition breakDisks;
    @Enumerated(EnumType.STRING)
    private VisualCondition gearCables;
    @Enumerated(EnumType.STRING)
    private VisualCondition mudguards;
    @Enumerated(EnumType.STRING)
    private VisualCondition stem;
    @Enumerated(EnumType.STRING)
    private VisualCondition rearGear;
    @Enumerated(EnumType.STRING)
    private VisualCondition frontGear;
    @Enumerated(EnumType.STRING)
    private VisualCondition rimsAndSpokes;
    @Enumerated(EnumType.STRING)
    private VisualCondition rearSuspension;
    @Enumerated(EnumType.STRING)
    private VisualCondition frontSuspension;
    @Enumerated(EnumType.STRING)
    private VisualCondition saddle;


    @Enumerated(EnumType.STRING)
    private FunctionalCondition rearLights;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition rearBreak;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition derailleurGears;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition display;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition gsmHolder;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition hubGear;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition headLights;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition frontBreak;
    @Enumerated(EnumType.STRING)
    private FunctionalCondition saddleSuspension;

    private String comment;

}
