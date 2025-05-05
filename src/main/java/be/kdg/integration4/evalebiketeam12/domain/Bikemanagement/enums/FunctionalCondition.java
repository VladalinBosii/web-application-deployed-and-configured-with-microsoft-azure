package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum FunctionalCondition {
    WORKING("+"),
    BROKEN("-"),
    NOT_APPLICABLE("n.v.t.");

    private final String symbol;

    FunctionalCondition(String symbol) {
        this.symbol = symbol;
    }

}
