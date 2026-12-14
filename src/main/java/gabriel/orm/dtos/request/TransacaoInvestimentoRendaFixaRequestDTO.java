package gabriel.orm.dtos.request;

import gabriel.orm.models.enums.EnumTipoIndexador;
import gabriel.orm.models.enums.EnumTipoOperacao;
import gabriel.orm.models.enums.EnumTipoRendaFixa;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaFixaRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaFixa tipoRendaFixa,
        String nomeTitulo,
        EnumTipoIndexador indexador,
        BigDecimal taxa,
        LocalDateTime dataVencimento
) {
}
