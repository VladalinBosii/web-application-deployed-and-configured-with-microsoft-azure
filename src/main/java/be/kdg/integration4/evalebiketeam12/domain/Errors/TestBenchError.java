package be.kdg.integration4.evalebiketeam12.domain.Errors;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
public class TestBenchError extends Error {
    @ManyToOne
    private Test test;

}
