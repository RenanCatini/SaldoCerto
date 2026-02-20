package com.renancatini.SaldoCerto.repository;

import com.renancatini.SaldoCerto.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findAllByOrderByDataDesc();

    @Query("select sum(t.valor) from Transacao t where t.usuario.id = :idUsuario and t.tipo = 'RECEITA'")
    BigDecimal ObtemReceita(Long idUsuario);

    @Query("select sum(t.valor) from Transacao t where t.usuario.id = :idUsuario and t.tipo = 'DESPESA'")
    BigDecimal ObtemDespesa(Long idUsuario);
}
