package com.petcare.controller;

import com.petcare.infra.security.TokenServiceJWT;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final TokenServiceJWT tokenServiceJWT;

    public AutenticacaoController(
            AuthenticationManager manager,
            TokenServiceJWT tokenServiceJWT) {

        this.manager = manager;
        this.tokenServiceJWT = tokenServiceJWT;
    }

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {

        try {
            Authentication autenticado =
                    new UsernamePasswordAuthenticationToken(
                            dados.login(),
                            dados.senha()
                    );

            Authentication at = manager.authenticate(autenticado);

            User user = (User) at.getPrincipal();

            String token = tokenServiceJWT.gerarToken(user);

            return ResponseEntity.ok(new DadosTokenJWT(token));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    private record DadosTokenJWT(String token) {
    }

    private record DadosAutenticacao(String login, String senha) {
    }
}
