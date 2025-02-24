package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@Entity
@DiscriminatorValue("BIKEOWNER")
@NoArgsConstructor
public class BikeOwner extends Profile {
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "owner")
    private final List<Bike> bikes= new ArrayList<>();
}
