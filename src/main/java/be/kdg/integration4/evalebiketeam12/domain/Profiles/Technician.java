package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("TECHNICIAN")
@NoArgsConstructor
@Requestable
public class Technician extends Profile {
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "technician")
    private final List<Test> tests= new ArrayList<>();

    @Setter
    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    private BikeShop bikeShop;

}
