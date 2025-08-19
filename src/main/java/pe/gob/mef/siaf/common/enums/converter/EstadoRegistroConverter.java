package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.EstadoRegistro;
import pe.gob.mef.siaf.common.exception.EstadoRegistroNoExisteException;

@Converter(autoApply = true)
public class EstadoRegistroConverter implements AttributeConverter<EstadoRegistro, String> {
    
    @Override
    public String convertToDatabaseColumn(EstadoRegistro attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public EstadoRegistro convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(EstadoRegistro.values())
                .filter(e -> e.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(EstadoRegistroNoExisteException::new);
    }
}
