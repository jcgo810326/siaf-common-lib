package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.TipoRegistro;
import pe.gob.mef.siaf.common.exception.TipoRegistroNoExisteException;

@Converter(autoApply = true)
public class TipoRegistroConverter implements AttributeConverter<TipoRegistro, String> {
    
    @Override
    public String convertToDatabaseColumn(TipoRegistro attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getNombre();
    }

    @Override
    public TipoRegistro convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(TipoRegistro.values())
                .filter(t -> t.getNombre().equals(dbData))
                .findFirst()
                .orElseThrow(TipoRegistroNoExisteException::new);
    }
}
