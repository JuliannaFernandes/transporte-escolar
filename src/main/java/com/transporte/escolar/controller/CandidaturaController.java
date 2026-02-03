package com.transporte.escolar.controller;

import com.transporte.escolar.dto.CandidaturaRequestDTO;
import com.transporte.escolar.model.Candidatura;
import com.transporte.escolar.service.CandidaturaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/candidaturas")
public class CandidaturaController {

    private final CandidaturaService candidaturaService;

    public CandidaturaController(CandidaturaService candidaturaService) {
        this.candidaturaService = candidaturaService;
    }

    @PostMapping
    public Candidatura candidatar(@RequestBody CandidaturaRequestDTO dto,
                                  HttpServletRequest request) {

        String email =
                (String) request.getAttribute("emailUsuario");

        return candidaturaService.candidatar(dto.getVagaId(), email);
    }
}
