package com.transporte.escolar.dto;

public class LoginResponseDTO {

    private boolean sucesso;
    private String tipo;
    private String mensagem;
    private String token;

    public LoginResponseDTO(boolean sucesso, String tipo, String mensagem, String token) {
        this.sucesso = sucesso;
        this.tipo = tipo;
        this.mensagem = mensagem;
        this.token = token;
    }

    public boolean isSucesso() { return sucesso; }
    public String getTipo() { return tipo; }
    public String getMensagem() { return mensagem; }
    public String getToken() { return token; }
}

