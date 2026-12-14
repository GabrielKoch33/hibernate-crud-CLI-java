package gabriel.orm.dtos.request;

import gabriel.orm.models.enums.EnumTipoOperacao;
import gabriel.orm.models.enums.EnumTipoRendaVariavel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaVariavelRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaVariavel tipoRendaVariavel,
        String ticker,
        int quantidadeComprada
) {
}
