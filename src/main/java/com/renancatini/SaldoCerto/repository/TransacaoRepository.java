package com.renancatini.SaldoCerto.repository;

import com.renancatini.SaldoCerto.model.Transacao;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findAllByOrderByDataDesc();

    @Query("select sum(t.valor) from Transacao t where t.usuario.id = :idUsuario and t.tipo = 'RECEITA' and t.data <= :dataLimite and t.data >= :dataInicio")
    BigDecimal ObtemReceita(Long idUsuario, LocalDate dataInicio, LocalDate dataLimite);

    @Query("select sum(t.valor) from Transacao t where t.usuario.id = :idUsuario and t.tipo = 'DESPESA' and t.data <= :dataLimite and t.data >= :dataInicio")
    BigDecimal ObtemDespesa(Long idUsuario, LocalDate dataInicio, LocalDate dataLimite);

    @Query("select distinct date_format(data, '%m/%Y') from Transacao t where t.usuario.id = :idUsuario")
    List<String> findAllMonths(Long idUsuario);
}
