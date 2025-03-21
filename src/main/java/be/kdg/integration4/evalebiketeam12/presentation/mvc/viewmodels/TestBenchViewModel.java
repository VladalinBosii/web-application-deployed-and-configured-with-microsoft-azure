package be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels;

import java.time.LocalDate;

public record TestBenchViewModel (
        long id,
        long version,
        LocalDate productionDate,
        String bikeShopName
){
}
