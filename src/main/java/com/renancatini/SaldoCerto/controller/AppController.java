package com.renancatini.SaldoCerto.controller;

import com.renancatini.SaldoCerto.dto.TransacaoRegistroDTO;
import com.renancatini.SaldoCerto.model.Usuario;
import com.renancatini.SaldoCerto.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AppController {

    @Autowired
    AppService appService;

    @GetMapping({"/dashboard", "/dashboard/{mesEscolhido}"})
    public String dashboard(@AuthenticationPrincipal Usuario usuarioLogado, @RequestParam(value = "mes", required = false) String mes, Model model){
        List<String> meses = appService.buscarMesesComTrasacoes(usuarioLogado.getId());

        if (mes == null || mes.isEmpty()) {
            mes = appService.obterMesAnoAtual();
        }

        model.addAttribute("mesAtual", appService.exibirMesEAno(mes));
        model.addAttribute("saldo", appService.obtemSaldo(usuarioLogado.getId(), mes));
        model.addAttribute("receita", appService.obtemReceita(usuarioLogado.getId(), mes));
        model.addAttribute("despesa", appService.obtemDespesa(usuarioLogado.getId(), mes));

        model.addAttribute("meses", meses);

        return "app/dashboard";
    }

    @PostMapping("/dashboard/transacao/criar")
    public String criar(@AuthenticationPrincipal Usuario usuarioLogado, TransacaoRegistroDTO transacaoRegistroDTO) {

        appService.registrarTransacao(transacaoRegistroDTO, usuarioLogado.getId());

        return "redirect:/dashboard";
    }


    @GetMapping("/extrato")
    public String extrato(@AuthenticationPrincipal Usuario usuarioLogado, Model model) {

        model.addAttribute("transacoes", appService.listaTransacoes(usuarioLogado.getId()));

        return "app/extrato";
    }

    @PostMapping("/extrato/{id}/excluir")
    public String excluir(@PathVariable Long id, @AuthenticationPrincipal Usuario usuarioLogado) {
        appService.apagar(id, usuarioLogado.getId());

        return "redirect:/extrato";
    }

}
