package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("ADMIN")
@NoArgsConstructor
@Requestable
public class Admin extends Profile {
    @ManyToOne(fetch= FetchType.LAZY)
    private BikeShop bikeShop;
}
