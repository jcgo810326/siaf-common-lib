package pe.gob.mef.siaf.common.enums.converter;

import java.util.stream.Stream;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import pe.gob.mef.siaf.common.enums.TipoCertificacion;
import pe.gob.mef.siaf.common.exception.TipoCertificacionNoExisteException;

@Converter(autoApply = true)
public class TipoCertificacionConverter implements AttributeConverter<TipoCertificacion, Integer> {
    
    @Override
    public Integer convertToDatabaseColumn(TipoCertificacion attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getValor();
    }

    @Override
    public TipoCertificacion convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }
        return Stream.of(TipoCertificacion.values())
                .filter(t -> t.getValor().equals(dbData))
                .findFirst()
                .orElseThrow(TipoCertificacionNoExisteException::new);
    }
}
