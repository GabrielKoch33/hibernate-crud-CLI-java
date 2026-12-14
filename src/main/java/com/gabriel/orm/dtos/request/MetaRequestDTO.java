package com.gabriel.orm.dtos.request;

import java.math.BigDecimal;

public record MetaRequestDTO(
        Long idCofrinho,
        BigDecimal valorAlvo
) {
}
