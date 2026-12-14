package com.gabriel.orm.dtos.request;

import java.math.BigDecimal;

public record CofrinhoRequestDTO(
        String nome,
        boolean hasAutoDeposito,
        BigDecimal valorAutoDeposito
) {
}
