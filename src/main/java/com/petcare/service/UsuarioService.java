package com.petcare.service;

import com.petcare.dto.DadosUsuario;
import com.petcare.model.usuario.Usuario;
import com.petcare.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario cadastrar(Usuario usuario) {
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public DadosUsuario buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.getReferenceById(id);

        return new DadosUsuario(usuario);
    }

    public List<DadosUsuario> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(DadosUsuario::new)
                .toList();
    }
}
