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

import java.time.LocalDate;

@Controller
public class AppController {

    @Autowired
    AppService appService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal Usuario usuarioLogado, Model model){
        int mes = LocalDate.now().getMonthValue();

        model.addAttribute("mesAtual", appService.obterMesAtual());
        model.addAttribute("saldo", appService.obtemSaldo(usuarioLogado.getId()));
        model.addAttribute("receita", appService.obtemReceita(usuarioLogado.getId()));
        model.addAttribute("despesa", appService.obtemDespesa(usuarioLogado.getId()));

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
