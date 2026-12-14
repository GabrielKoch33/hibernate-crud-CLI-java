package com.gabriel.orm.models;

import com.gabriel.orm.models.enums.EnumTipoInvestimento;
import com.gabriel.orm.models.enums.EnumTipoOperacao;
import com.gabriel.orm.models.enums.EnumTipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class TransacaoInvestimento extends TransacaoBase {
    private final Long idTransacaoInvestimento;
    private final EnumTipoInvestimento tipoInvestimento;

    protected TransacaoInvestimento(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                    LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                    EnumTipoInvestimento enumTipoInvestimento, Long idTransacaoInvestimento)
    {
        super(id, usuarioTransacao, enumTipoOperacao, EnumTipoTransacao.INVESTIMENTO, dataTransacao, valorTransacao);
        this.idTransacaoInvestimento = idTransacaoInvestimento;
        this.tipoInvestimento        = enumTipoInvestimento;
    }

    public Long getIdTransacaoInvestimento() {
        return idTransacaoInvestimento;
    }

    public EnumTipoInvestimento getTipoInvestimento() {
        return tipoInvestimento;
    }
}
