package com.renancatini.SaldoCerto.dto;

import com.renancatini.SaldoCerto.model.Categoria;
import com.renancatini.SaldoCerto.model.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoRegistroDTO(
    String descricao,
    BigDecimal valor,
    LocalDate data,
    TipoTransacao tipo,
    String categoria
) {}
