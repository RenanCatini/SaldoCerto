package com.renancatini.SaldoCerto.controller;

import com.renancatini.SaldoCerto.dto.UsuarioRegistroDTO;
import com.renancatini.SaldoCerto.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Controlador responsável por fazer a autenticação de login e registro

@Controller
public class AuthController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/login")
    public String login(String error, Model model) {
        if (error != null) {
            model.addAttribute("erro", "Usuário ou senha inválidos!");
        }
        return "auth/login";
    }

    @GetMapping("/registrar")
    public String registrar() {
        return "auth/registrar";
    }

    @PostMapping("/registrar/criar")
    public String registrar(UsuarioRegistroDTO usuarioRegistroDTO, RedirectAttributes attributes) {
        String erro = usuarioService.registrar(usuarioRegistroDTO);

        if (erro != null) {
            attributes.addFlashAttribute("erro", erro);
            return "redirect:/registrar";
        }

        attributes.addFlashAttribute("sucesso", "Cadastro realizado! Agora você já pode entrar.");
        return "redirect:/login";
    }



}
