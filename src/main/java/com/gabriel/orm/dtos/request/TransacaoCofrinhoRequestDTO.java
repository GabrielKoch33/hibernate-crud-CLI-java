package com.gabriel.orm.dtos.request;

import com.gabriel.orm.models.enums.EnumTipoOperacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoCofrinhoRequestDTO(
        EnumTipoOperacao tipoOperacao,
        LocalDateTime dataTransacao,
        BigDecimal valorTransacao,
        Long idCofrinho
) {
}
