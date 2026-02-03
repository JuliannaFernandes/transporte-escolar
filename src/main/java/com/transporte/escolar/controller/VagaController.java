package com.transporte.escolar.controller;

import com.transporte.escolar.dto.VagaRequestDTO;
import com.transporte.escolar.dto.VagaResponseDTO;
import com.transporte.escolar.model.Vaga;
import com.transporte.escolar.service.VagaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vagas")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @PostMapping
    public Vaga criarVaga(@RequestBody VagaRequestDTO dto,
                          HttpServletRequest request) {

        String emailMotorista =
                (String) request.getAttribute("emailUsuario");

        return vagaService.criarVaga(dto, emailMotorista);
    }

    @GetMapping
    public List<Vaga> listar() {
        return vagaService.listar();
    }
}
