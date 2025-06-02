package be.kdg.integration4.evalebiketeam12.presentation.customValidations;

import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

public class UniqueChassisNumberValidator implements ConstraintValidator<UniqueChassisNumber, String> {

    @Autowired
    private BikeRepository bikeRepository;

    @Override
    public boolean isValid(String chassisNumber, ConstraintValidatorContext constraintValidatorContext) {
        if (chassisNumber == null || chassisNumber.isBlank()) {
            return true; // @NotBlank handles this
        }
        return !bikeRepository.existsByChassisNumber(chassisNumber);
    }
}
