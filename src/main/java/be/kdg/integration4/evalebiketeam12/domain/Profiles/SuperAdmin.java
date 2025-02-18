package be.kdg.integration4.evalebiketeam12.domain.Profiles;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("SUPERADMIN")
@NoArgsConstructor
public class SuperAdmin extends Profile {
}
