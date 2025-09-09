package com.spring_boot_gimnasio.configuration.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.spring_boot_gimnasio.presentation.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
// Esta clase se activa cuando el usuario no está autenticado (no envió token, o el token es inválido/expirado)

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        // Método sobrescrito que maneja el caso de falta de autenticación.

        ApiError apiError = new ApiError();
        apiError.setBackendMessage(authException.getLocalizedMessage()); // Mensaje de error del backend
        apiError.setUrl(request.getRequestURL().toString()); // URL solicitada
        apiError.setMethod(request.getMethod()); // Método HTTP utilizado (GET, POST, etc.)
        apiError.setMessage("No autenticado. Debes iniciar sesión para acceder a este recurso.");
        apiError.setTimestamp(LocalDateTime.now());

        response.setContentType(MediaType.APPLICATION_JSON_VALUE); // contenido de la respuesta en formato JSON
        response.setStatus(HttpStatus.UNAUTHORIZED.value()); // 401 Unauthorized

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        response.getWriter().write(objectMapper.writeValueAsString(apiError));
    }
}
