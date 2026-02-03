package com.transporte.escolar.service;

import com.transporte.escolar.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {
        Usuario responsavel = new Usuario();
        responsavel.setId(1L);
        responsavel.setNome("João Silva");
        responsavel.setEmail("joao@email.com");
        responsavel.setSenha("123");
        responsavel.setTipo("RESPONSAVEL");

        Usuario motorista = new Usuario();
        motorista.setId(2L);
        motorista.setNome("Carlos Souza");
        motorista.setEmail("carlos@email.com");
        motorista.setSenha("123");
        motorista.setTipo("MOTORISTA");

        usuarios.add(responsavel);
        usuarios.add(motorista);
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(email)) {
                return usuario;
            }
        }
        return null;
    }

    public Usuario autenticar(String email, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(email)
                    && usuario.getSenha() != null
                    && usuario.getSenha().equals(senha)) {
                return usuario;
            }
        }
        return null;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }
}
