package com.transporte.escolar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/motorista")
public class MotoristaController {

    @GetMapping("/home")
    public String home() {
        return "Bem-vindo, motorista! Aqui você cadastra e gerencia vagas.";
    }
}
