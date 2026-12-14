package gabriel.orm.dtos.response;

import gabriel.orm.models.enums.EnumTipoOperacao;
import gabriel.orm.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponseDTO(
        Long idTransacao,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao
) {
}
