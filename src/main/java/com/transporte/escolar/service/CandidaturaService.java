package com.transporte.escolar.service;

import com.transporte.escolar.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CandidaturaService {

    private final UsuarioService usuarioService;
    private final VagaService vagaService;

    private List<Candidatura> candidaturas = new ArrayList<>();

    public CandidaturaService(UsuarioService usuarioService,
                              VagaService vagaService) {
        this.usuarioService = usuarioService;
        this.vagaService = vagaService;
    }

    public Candidatura candidatar(Long vagaId, String emailResponsavel) {

        Usuario responsavel =
                usuarioService.buscarPorEmail(emailResponsavel);

        Vaga vaga = vagaService.buscarPorId(vagaId);

        Candidatura c = new Candidatura();
        c.setId((long) (candidaturas.size() + 1));
        c.setResponsavel(responsavel);
        c.setVaga(vaga);

        candidaturas.add(c);
        return c;
    }

    public List<Candidatura> listarPorVaga(Long vagaId) {
        return candidaturas.stream()
                .filter(c -> c.getVaga().getId().equals(vagaId))
                .toList();
    }
}
