package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("TECHNICIAN")
@NoArgsConstructor
@Registerable
@Getter
public class Technician extends Profile{
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "technician")
    private final List<Test> tests= new ArrayList<>();
}
