package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.Estado;
import pe.gob.mef.siaf.common.exception.EstadoNoExisteException;

@Converter(autoApply = true)
public class EstadoConverter implements AttributeConverter<Estado, String> {
    
    @Override
    public String convertToDatabaseColumn(Estado attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public Estado convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(Estado.values())
                .filter(e -> e.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(EstadoNoExisteException::new);
    }
}
