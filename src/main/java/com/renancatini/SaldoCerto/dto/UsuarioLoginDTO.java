package com.renancatini.SaldoCerto.dto;

public record UsuarioLoginDTO(
        String username,
        String senha,
        String lembrar
) {
}
