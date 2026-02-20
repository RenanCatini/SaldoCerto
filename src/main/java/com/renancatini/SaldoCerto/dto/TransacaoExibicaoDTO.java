package com.renancatini.SaldoCerto.dto;

import com.renancatini.SaldoCerto.model.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoExibicaoDTO(
        Long id,
    String descricao,
    String valor,
    String data,
    String tipo,
    String categoria
) {}
