package com.spring_boot_gimnasio.configuration.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.spring_boot_gimnasio.presentation.dto.ApiError;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
// Esta clase se activa cuando el usuario sí está autenticado (tiene JWT válido) pero no tiene permisos suficientes

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        // Método sobrescrito que maneja el caso de falta de autorizacion.

        ApiError apiError = new ApiError();
        apiError.setBackendMessage(accessDeniedException.getLocalizedMessage()); // Mensaje de error del backend
        apiError.setUrl(request.getRequestURL().toString()); // URL solicitada
        apiError.setMethod(request.getMethod()); // Método HTTP utilizado (GET, POST, etc.)
        apiError.setMessage("Acceso denegado. No tienes los permisos necesarios para acceder a esta función. " +
                "Por favor, contacta al administrador si crees que esto es un error.");
        apiError.setTimestamp(LocalDateTime.now() );

        response.setContentType(MediaType.APPLICATION_JSON_VALUE); // contenido de la respuesta en formato JSON
        response.setStatus(HttpStatus.FORBIDDEN.value()); // 403 Forbidden

        ObjectMapper objectMapper = new ObjectMapper(); // Para convertir el objeto a JSON
        objectMapper.registerModule(new JavaTimeModule()); // Registra el módulo para manejar LocalDateTime

        String apiErrorAsJson = objectMapper.writeValueAsString(apiError); // convierte en JSON string

        response.getWriter().write(apiErrorAsJson);

    }
}
