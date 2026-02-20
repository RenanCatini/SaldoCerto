package com.renancatini.SaldoCerto.service;

import com.renancatini.SaldoCerto.dto.UsuarioLoginDTO;
import com.renancatini.SaldoCerto.dto.UsuarioRegistroDTO;
import com.renancatini.SaldoCerto.model.Usuario;
import com.renancatini.SaldoCerto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Registrar novo usuario
    public String registrar(UsuarioRegistroDTO dto) {

        String username = dto.username();

        if(username.contains(" ")) {
            return "O nome de usuário não pode conter espaços!";
        }
        if(username.length() < 3 || username.length() > 20) {
            return "O nome de usuário tem que ter entre 3 e 20 caracteres!";
        }
        if(!username.matches("^[a-zA-Z0-9._]+$")) {
            return "Use apenas letras, números, '.' ou '_' no usuário.";
        }

        // Validação de senha
        if(!dto.senha().equals(dto.confirmaSenha())){
            return "As senhas não coincidem!";
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(dto.nome());
        novoUsuario.setUsername(dto.username());
        novoUsuario.setSenha(dto.senha());

        try{
            usuarioRepository.save(novoUsuario);
            return null;
        } catch (Exception e) {
            return "Erro ao cadastrar: Verifique se o usuário já existe.";
        }
    }

    public Usuario autenticar(UsuarioLoginDTO dto) {
        return usuarioRepository.Login(dto.username(), dto.senha());
    }



}
