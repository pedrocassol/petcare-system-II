package com.petcare.dto;

import com.petcare.model.usuario.Usuario;

public record DadosUsuario(
        Long id,
        String login,
        String permissao
) {
    public DadosUsuario(Usuario usuario) {
        this(
                usuario.getId(),
                usuario.getLogin(),
                usuario.getPermissao()
        );
    }
}