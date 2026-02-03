package com.transporte.escolar.controller;

import com.transporte.escolar.dto.LoginRequestDTO;
import com.transporte.escolar.dto.LoginResponseDTO;
import com.transporte.escolar.model.Usuario;
import com.transporte.escolar.service.UsuarioService;
import com.transporte.escolar.security.TokenUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {

        Usuario autenticado = usuarioService.autenticar(
                request.getEmail(),
                request.getSenha()
        );

        if (autenticado == null) {
            return new LoginResponseDTO(
                    false,
                    null,
                    "Email ou senha inválidos",
                    null
            );
        }

        String token = TokenUtil.gerarToken(
                autenticado.getEmail(),
                autenticado.getTipo()
        );

        return new LoginResponseDTO(
                true,
                autenticado.getTipo(),
                "Login realizado com sucesso",
                token
        );
    }
}
