package be.kdg.integration4.evalebiketeam12.presentation.customValidations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniqueChassisNumberValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueChassisNumber {
    String message() default "Chassis number must be unique";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
