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
import java.time.format.TextStyle;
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

    public String obterMesAtual() {
        String mesAtual = LocalDate.now().getMonth().getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
        return mesAtual.substring(0, 1).toUpperCase() + mesAtual.substring(1);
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

    public BigDecimal obtemSaldo(Long idUsuario) {
        return obtemReceita(idUsuario).subtract(obtemDespesa(idUsuario));
    }

    public BigDecimal obtemReceita(Long idUsuario) {
        BigDecimal receita = transacaoRepository.ObtemReceita(idUsuario);
        return receita == null ? BigDecimal.ZERO : receita;
    }

    public BigDecimal obtemDespesa(Long idUsuario) {
        BigDecimal despesa = transacaoRepository.ObtemDespesa(idUsuario);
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
}
