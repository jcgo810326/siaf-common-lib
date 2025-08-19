package pe.gob.mef.siaf.common.api.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AnioValidator implements ConstraintValidator<Anio, Object> {
    private Integer min;
    private Integer max;

    @Override
    public void initialize(Anio constraintAnnotation) {
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        String regex = "\\d+";
        int anio = 0;
        
        if (value == null) {
            return true;
        }
        
        if (!(value instanceof String) && !(value instanceof Integer)) {
            return false;
        }
        
        if (value instanceof String && ((String) value).length() <= 4 && ((String) value).matches(regex)) {
            anio = Integer.valueOf((String) value);
        } else if (value instanceof Integer) {
            anio = (Integer) value;
        } else {
            return false;
        }
        
        return anio >= this.min && anio <= this.max;
    }
}
