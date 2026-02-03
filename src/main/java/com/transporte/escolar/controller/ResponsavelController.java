package com.transporte.escolar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/responsavel")
public class ResponsavelController {

    @GetMapping("/home")
    public String home() {
        return "Bem-vindo, responsável! Aqui você verá as vagas disponíveis.";
    }
}
