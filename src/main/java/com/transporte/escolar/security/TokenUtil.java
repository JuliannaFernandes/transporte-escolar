package com.transporte.escolar.security;

import java.util.Base64;

public class TokenUtil {

    private static final String SECRET = "transporte-escolar-secret";

    public static String gerarToken(String email, String tipo) {
        String conteudo = email + ":" + tipo + ":" + SECRET;
        return Base64.getEncoder().encodeToString(conteudo.getBytes());
    }

    public static String[] decodificarToken(String token) {
        String decoded = new String(Base64.getDecoder().decode(token));
        return decoded.split(":"); // [email, tipo, secret]
    }

    public static String validarToken(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token));
            if (!decoded.endsWith(SECRET)) {
                return null;
            }
            return decoded;
        } catch (Exception e) {
            return null;
        }
    }
}