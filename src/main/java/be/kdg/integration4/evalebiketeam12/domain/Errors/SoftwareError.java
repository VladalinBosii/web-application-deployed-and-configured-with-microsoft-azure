package be.kdg.integration4.evalebiketeam12.domain.Errors;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
public class SoftwareError extends Error {
    private String page;
    @ManyToOne(fetch = FetchType.LAZY)
    private Profile profile;
}
