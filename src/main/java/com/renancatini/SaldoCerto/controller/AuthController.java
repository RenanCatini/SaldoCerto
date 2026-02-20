package com.renancatini.SaldoCerto.controller;

import com.renancatini.SaldoCerto.dto.UsuarioLoginDTO;
import com.renancatini.SaldoCerto.dto.UsuarioRegistroDTO;
import com.renancatini.SaldoCerto.model.Usuario;
import com.renancatini.SaldoCerto.service.CookieService;
import com.renancatini.SaldoCerto.service.UsuarioService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

// Controlador responsável por fazer a autenticação de login e registro

@Controller
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @PostMapping("/login/autenticar")
    public String autenticar(Model model, UsuarioLoginDTO usuarioLoginDTO, HttpServletResponse response) {

        Usuario usuario = usuarioService.autenticar(usuarioLoginDTO);

        if(usuario != null) {
            int tempoLogado = 60 * 10;
            if(usuarioLoginDTO.lembrar() != null) tempoLogado = 60*60*24*365; // 1 Ano de Cookie
            CookieService.setCookie(response, "usuarioId", String.valueOf(usuario.getId()), tempoLogado);
            String primeiroNome = usuario.getNome().split(" ")[0];
            CookieService.setCookie(response, "nomeUsuario", primeiroNome, tempoLogado);
            CookieService.setCookie(response, "usernameUsuario", usuario.getUsername(), tempoLogado);

            return "redirect:/dashboard";
        }


        model.addAttribute("erro", "Usuário ou senha inválidos!");
        return "auth/login";
    }



    @GetMapping("/registrar")
    public String registrar() {
        return "auth/registrar";
    }

    @PostMapping("/registrar/criar")
    public String registrar(UsuarioRegistroDTO usuarioRegistroDTO, Model model) {

        String erro = usuarioService.registrar(usuarioRegistroDTO);

        if(erro != null) {
            model.addAttribute("erro", erro);
            return "auth/registrar";
        }

        return "redirect:/login";
    }



}
