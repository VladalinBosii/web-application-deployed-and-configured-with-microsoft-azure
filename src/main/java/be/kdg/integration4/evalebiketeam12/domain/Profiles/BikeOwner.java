package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.ArrayList;
import java.util.List;


@Entity
@DiscriminatorValue("BIKEOWNER")
@NoArgsConstructor
@Data
@Registerable
public class BikeOwner extends Profile {
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private final List<Bike> bikes = new ArrayList<>();

    @Override
    public void addBikeShop(BikeShop bikeShop) {
        bikeShop.getProfiles().add(this);
        this.getBikeShops().add(bikeShop);
    }

    public void removeBikeShop(BikeShop bikeShop) {
        this.getBikeShops().remove(bikeShop);
        bikeShop.getProfiles().remove(this);
    }
}
