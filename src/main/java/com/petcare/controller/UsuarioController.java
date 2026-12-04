package com.petcare.controller;

import com.petcare.dto.DadosUsuario;
import com.petcare.model.usuario.Usuario;
import com.petcare.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<DadosUsuario> criar(
            @RequestBody @Valid Usuario usuario,
            UriComponentsBuilder uriBuilder) {

        Usuario novoUsuario = usuarioService.cadastrar(usuario);

        URI uri = uriBuilder
                .path("/usuarios/{id}")
                .buildAndExpand(novoUsuario.getId())
                .toUri();

        return ResponseEntity.created(uri).body(new DadosUsuario(novoUsuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosUsuario> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<DadosUsuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }
}
