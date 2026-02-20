package com.renancatini.SaldoCerto.controller;

import com.renancatini.SaldoCerto.dto.TransacaoRegistroDTO;
import com.renancatini.SaldoCerto.service.AppService;
import com.renancatini.SaldoCerto.service.CookieService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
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
    private String dashboard(Model model, HttpServletRequest request){
        Long idLogado = Long.parseLong(CookieService.getCookie(request, "usuarioId"));
        int mes = LocalDate.now().getMonthValue();

        model.addAttribute("mesAtual", appService.obterMesAtual());
        model.addAttribute("saldo", appService.obtemSaldo(idLogado));
        model.addAttribute("receita", appService.obtemReceita(idLogado));
        model.addAttribute("despesa", appService.obtemDespesa(idLogado));

        return "app/dashboard";
    }

    @PostMapping("/dashboard/transacao/criar")
    private String criar(TransacaoRegistroDTO transacaoRegistroDTO, HttpServletRequest request) {

        Long idLogado = Long.parseLong(CookieService.getCookie(request, "usuarioId"));
        appService.registrarTransacao(transacaoRegistroDTO, idLogado);

        return "redirect:/dashboard";
    }



    @GetMapping("/extrato")
    private String extrato(Model model, HttpServletRequest request) {
        Long idLogado = Long.parseLong(CookieService.getCookie(request, "usuarioId"));

        model.addAttribute("transacoes", appService.listaTransacoes(idLogado));

        return "app/extrato";
    }

    @PostMapping("/extrato/{id}/excluir")
    private String excluir(@PathVariable Long id) {
        appService.apagar(id);

        return "redirect:/extrato";
    }




    @GetMapping("/sair")
    private String sair(HttpServletResponse response) {
        CookieService.setCookie(response, "usuarioId", "", 0);
        CookieService.setCookie(response, "nomeUsuario", "", 0);
        CookieService.setCookie(response, "usernameUsuario", "", 0);

        return "redirect:/";
    }

}
