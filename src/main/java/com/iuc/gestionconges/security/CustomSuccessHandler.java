package com.iuc.gestionconges.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        for (GrantedAuthority auth : authentication.getAuthorities()) {
            if (auth.getAuthority().equals("ROLE_ADMIN")) {
                response.sendRedirect("/dashboard"); // Redirection admin
                return;
            } else if (auth.getAuthority().equals("ROLE_EMPLOYE")) {
                response.sendRedirect("/dashboard"); // Redirection employé (même page ici)
                return;
            }
        }

        // Si aucun rôle ne correspond
        response.sendRedirect("/login?error");
    }
}
