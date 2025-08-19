package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.Fase;
import pe.gob.mef.siaf.common.exception.FaseNoExisteException;

@Converter(autoApply = true)
public class FaseConverter implements AttributeConverter<Fase, String> {
    
    @Override
    public String convertToDatabaseColumn(Fase attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public Fase convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(Fase.values())
                .filter(f -> f.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(FaseNoExisteException::new);
    }
}
