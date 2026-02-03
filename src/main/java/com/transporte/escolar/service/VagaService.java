package com.transporte.escolar.service;

import com.transporte.escolar.dto.VagaRequestDTO;
import com.transporte.escolar.model.Usuario;
import com.transporte.escolar.model.Vaga;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class VagaService {

    private final UsuarioService usuarioService;
    private List<Vaga> vagas = new ArrayList<>();

    public VagaService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public Vaga criarVaga(VagaRequestDTO dto, String emailMotorista) {

        Usuario motorista =
                usuarioService.buscarPorEmail(emailMotorista);

        Vaga vaga = new Vaga();
        vaga.setId((long) (vagas.size() + 1));
        vaga.setEscola(dto.getEscola());
        vaga.setBairro(dto.getBairro());
        vaga.setTurno(dto.getTurno());
        vaga.setVagasDisponiveis(dto.getVagasDisponiveis());
        vaga.setMotoristaId(motorista.getId());

        vagas.add(vaga);
        return vaga;
    }

    public Vaga buscarPorId(Long id) {
        return vagas.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Vaga> listar() {
        return vagas;
    }
}

