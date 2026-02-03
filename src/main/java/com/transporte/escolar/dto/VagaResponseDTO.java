package com.transporte.escolar.dto;

public class VagaResponseDTO {

    private Long id;
    private String escola;
    private String bairro;
    private String turno;
    private int vagasDisponiveis;

    public VagaResponseDTO(Long id, String escola, String bairro, String turno, int vagasDisponiveis) {
        this.id = id;
        this.escola = escola;
        this.bairro = bairro;
        this.turno = turno;
        this.vagasDisponiveis = vagasDisponiveis;
    }

    public Long getId() {
        return id;
    }

    public String getEscola() {
        return escola;
    }

    public String getBairro() {
        return bairro;
    }

    public String getTurno() {
        return turno;
    }

    public int getVagasDisponiveis() {
        return vagasDisponiveis;
    }
}
