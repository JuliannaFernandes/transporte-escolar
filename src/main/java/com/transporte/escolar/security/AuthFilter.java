package com.transporte.escolar.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        if (path.equals("/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = authHeader.replace("Bearer ", "");
        String[] dados = TokenUtil.decodificarToken(token);

        String email = dados[0];
        String tipo = dados[1];

        if (path.equals("/candidaturas") && request.getMethod().equals("POST")) {
            if (!tipo.equals("RESPONSAVEL")) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
        }


        request.setAttribute("emailUsuario", email);
        request.setAttribute("tipoUsuario", tipo);


        filterChain.doFilter(request, response);
    }
}
