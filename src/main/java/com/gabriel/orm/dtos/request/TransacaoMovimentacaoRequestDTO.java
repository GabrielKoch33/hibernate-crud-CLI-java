package com.gabriel.orm.dtos.request;

import com.gabriel.orm.models.enums.EnumMeioDePagamento;
import com.gabriel.orm.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoMovimentacaoRequestDTO(
        BigDecimal valorTransacao,
        String descricao,
        LocalDateTime dataTransacao,
        Long idCategoria,
        EnumTipoOperacao tipoOperacao,
        EnumMeioDePagamento meioDePagamento
) {
}
