package pe.gob.mef.siaf.common.api.validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = {AnioValidator.class})
@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Anio {
    String message() default "El año debe tener sólo digitos, mayor o igual que {min} y menor o igual que {max}";

    int min() default 2000;

    int max() default 2050;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
