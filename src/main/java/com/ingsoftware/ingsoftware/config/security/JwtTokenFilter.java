package com.ingsoftware.ingsoftware.config.security;

import com.ingsoftware.ingsoftware.service.impl.UserDetailsImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtTokenFilter extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(JwtTokenFilter.class);

    @Autowired
    private JwtProvider provider;

    @Autowired
    private UserDetailsImpl userDetails;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // ✅ LOG para debugging
        logger.info("Procesando request: {} {}", request.getMethod(), request.getRequestURI());

        try {
            String token = getToken(request);

            if (token != null) {
                logger.info("Token encontrado, validando...");

                if (provider.validateToken(token)) {
                    logger.info("Token válido, autenticando usuario...");
                    String nombreUsuario = provider.getUsernameFromToken(token);
                    UserDetails principal = userDetails.loadUserByUsername(nombreUsuario);

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.info("Usuario autenticado: {}", nombreUsuario);
                } else {
                    logger.warn("Token inválido");
                }
            } else {
                logger.info("No se encontró token en la solicitud");
            }
        } catch (Exception e) {
            logger.error("Error al procesar token JWT: {}", e.getMessage(), e);
        }

        filterChain.doFilter(request, response);
    }

    private String getToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.replace("Bearer ", "");
        }
        return null;
    }

}
