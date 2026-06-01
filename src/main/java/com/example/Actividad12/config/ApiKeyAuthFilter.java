package com.example.Actividad12.config;

import com.example.Actividad12.features.application.repositories.IApplicationRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@AllArgsConstructor
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private final IApplicationRepository applicationRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Solo protegemos el POST de logs
        if (request.getMethod().equals("POST") &&
            request.getRequestURI().startsWith("/api/logs")) {

            String apiKey = request.getHeader("X-API-KEY");

            if (apiKey == null || apiKey.isBlank()) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("""
                    {
                        "title": "Unauthorized",
                        "status": 401,
                        "detail": "Falta el header X-API-KEY"
                    }
                """);
                return;
            }

            boolean exists = applicationRepository.findByApiKey(apiKey).isPresent();

            if (!exists) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("""
                    {
                        "title": "Unauthorized",
                        "status": 401,
                        "detail": "API Key inválida o inexistente"
                    }
                """);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
