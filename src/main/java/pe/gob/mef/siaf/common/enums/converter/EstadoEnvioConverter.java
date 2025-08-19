package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.EstadoEnvio;
import pe.gob.mef.siaf.common.exception.EstadoEnvioNoExisteException;

@Converter(autoApply = true)
public class EstadoEnvioConverter implements AttributeConverter<EstadoEnvio, String> {
    
    @Override
    public String convertToDatabaseColumn(EstadoEnvio attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public EstadoEnvio convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(EstadoEnvio.values())
                .filter(e -> e.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(EstadoEnvioNoExisteException::new);
    }
}
