package pe.gob.mef.siaf.common.api.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MesValidator implements ConstraintValidator<Mes, Object> {
    
    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        return value == null || (value instanceof Integer && (Integer) value >= 1 && (Integer) value <= 12);
    }
}
