package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
@DiscriminatorValue("BIKEOWNER")
@NoArgsConstructor
@Data
@Registerable
public class BikeOwner extends Profile {
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    private final List<Bike> bikes = new ArrayList<>();
}
