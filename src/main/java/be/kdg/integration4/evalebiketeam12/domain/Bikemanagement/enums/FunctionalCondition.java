package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums;

import lombok.Getter;

@Getter
public enum FunctionalCondition {
    WORKING("+"),
    BROKEN("-"),
    NOT_APPLICABLE("n.v.t.");

    private final String value;

    FunctionalCondition(String value) {
        this.value = value;
    }

}
