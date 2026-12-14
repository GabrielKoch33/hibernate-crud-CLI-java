package com.gabriel.orm.dtos.response;

import com.gabriel.orm.models.enums.EnumTipoIndexador;
import com.gabriel.orm.models.enums.EnumTipoInvestimento;
import com.gabriel.orm.models.enums.EnumTipoOperacao;
import com.gabriel.orm.models.enums.EnumTipoRendaFixa;
import com.gabriel.orm.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoInvestimentoRendaFixaResponseDTO(
        Long idTransacao,
        Long idTransacaoInvestimento,
        Long idInvestimentoRendaFixa,
        Long idUsuario,
        EnumTipoTransacao tipoTransacao,
        EnumTipoOperacao tipoOperacao,
        EnumTipoInvestimento tipoInvestimento,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        EnumTipoRendaFixa tipoRendaFixa,
        String nomeTitulo,
        EnumTipoIndexador indexador,
        BigDecimal taxa,
        LocalDateTime dataVencimento
) {
}
