package com.renancatini.SaldoCerto.service;

import com.renancatini.SaldoCerto.dto.TransacaoExibicaoDTO;
import com.renancatini.SaldoCerto.dto.TransacaoRegistroDTO;
import com.renancatini.SaldoCerto.model.Transacao;
import com.renancatini.SaldoCerto.repository.CategoriaRepository;
import com.renancatini.SaldoCerto.repository.TransacaoRepository;
import com.renancatini.SaldoCerto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class AppService {

    @Autowired
    TransacaoRepository transacaoRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    CategoriaRepository categoriaRepository;

    public String exibirMesEAno(String mesEAno) {
        DateTimeFormatter formatadorEntrada = DateTimeFormatter.ofPattern("MM/yyyy");
        YearMonth data = YearMonth.parse(mesEAno, formatadorEntrada);

        String nomeMes = data.getMonth().getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
        nomeMes = nomeMes.substring(0, 1).toUpperCase() + nomeMes.substring(1);

        return nomeMes + " de " + data.getYear();
    }

    public String obterMesAnoAtual() {
        LocalDate hoje = LocalDate.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("MM/yyyy");

        return hoje.format(formatador);
    }

    public void registrarTransacao(TransacaoRegistroDTO dto, Long idUsuario) {

        Transacao transacao = new Transacao();
        transacao.setDescricao(dto.descricao());
        transacao.setValor(dto.valor());
        transacao.setData(dto.data());
        transacao.setCategoria(categoriaRepository.EncontraCategoria(dto.categoria()));
        transacao.setTipo(dto.tipo());
        transacao.setUsuario(usuarioRepository.getReferenceById(idUsuario));

        transacaoRepository.save(transacao);
    }

    public BigDecimal obtemSaldoDoMes(Long idUsuario, String mesEAno) {
        return obtemReceita(idUsuario, mesEAno).subtract(obtemDespesa(idUsuario, mesEAno));
    }

    public BigDecimal obtemReceita(Long idUsuario, String mesEAno) {
        LocalDate dataLimite = converteData(mesEAno);
        LocalDate dataInicio = dataLimite.with(TemporalAdjusters.firstDayOfMonth());

        BigDecimal receita = transacaoRepository.ObtemReceita(idUsuario, dataInicio, dataLimite);

        return receita == null ? BigDecimal.ZERO : receita;
    }

    public BigDecimal obtemDespesa(Long idUsuario, String mesEAno) {
        LocalDate dataLimite = converteData(mesEAno);
        LocalDate dataInicio = dataLimite.with(TemporalAdjusters.firstDayOfMonth());


        BigDecimal despesa = transacaoRepository.ObtemDespesa(idUsuario, dataInicio, dataLimite);

        return despesa == null ? BigDecimal.ZERO : despesa;
    }

    public List<TransacaoExibicaoDTO> listaTransacoes(Long idUsuario) {
        List<Transacao> transacaoList = transacaoRepository.findAllByOrderByDataDesc();

        List<TransacaoExibicaoDTO> listaExibicao = new ArrayList<>();

        for(Transacao t : transacaoList) {
            if(t.getUsuario().getId().equals(idUsuario)) {
                TransacaoExibicaoDTO transacaoExibicaoDTO = new TransacaoExibicaoDTO(
                        t.getId(),
                        t.getDescricao(),
                        t.getValor().toString(),
                        t.getData().toString(),
                        t.getTipo().getDescricao(),
                        t.getCategoria().getNome()
                );

                listaExibicao.add(transacaoExibicaoDTO);
            }
        }

        return listaExibicao;
    }

    public void apagar(Long transacaoID, Long usuarioId) {
        Transacao transacao = transacaoRepository.getReferenceById(transacaoID);

        if(transacao.getUsuario().getId().equals(usuarioId))
            transacaoRepository.delete(transacao);
    }

    public List<String> buscarMesesComTrasacoes(Long usuarioId) {
        return transacaoRepository.findAllMonths(usuarioId);
    }

    public LocalDate converteData(String dataEntrada) {
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("MM/yyyy");
        YearMonth anoMes = YearMonth.parse(dataEntrada, formatador);

        return anoMes.atEndOfMonth();
    }

}
