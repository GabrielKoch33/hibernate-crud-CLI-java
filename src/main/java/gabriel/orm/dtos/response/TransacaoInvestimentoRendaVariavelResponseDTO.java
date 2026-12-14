package gabriel.orm.dtos.response;

import gabriel.orm.models.enums.EnumTipoInvestimento;
import gabriel.orm.models.enums.EnumTipoOperacao;
import gabriel.orm.models.enums.EnumTipoRendaVariavel;
import gabriel.orm.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaVariavelResponseDTO(
        Long idTransacao,
        Long idTransacaoInvestimento,
        Long idInvestimentoRendaVariavel,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        EnumTipoInvestimento tipoInvestimento,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaVariavel tipoRendaVariavel,
        String ticker,
        int quantidadeComprada
) {
}
