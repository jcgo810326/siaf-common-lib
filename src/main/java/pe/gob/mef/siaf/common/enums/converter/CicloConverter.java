package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.Ciclo;
import pe.gob.mef.siaf.common.exception.CicloNoExisteException;

@Converter(autoApply = true)
public class CicloConverter implements AttributeConverter<Ciclo, String> {
    
    @Override
    public String convertToDatabaseColumn(Ciclo attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public Ciclo convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(Ciclo.values())
                .filter(c -> c.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(CicloNoExisteException::new);
    }
}
