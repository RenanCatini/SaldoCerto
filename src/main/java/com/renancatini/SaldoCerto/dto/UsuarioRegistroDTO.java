package com.renancatini.SaldoCerto.dto;

public record UsuarioRegistroDTO(
        String nome,
        String username,
        String senha,
        String confirmaSenha
) {
}
