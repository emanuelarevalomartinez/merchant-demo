package com.merchant.core.config.security;

import com.merchant.core.shared.exceptions.ErrorMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        ErrorMessage errorMessage = (ErrorMessage) request.getAttribute("JWT_ERROR");

        if (errorMessage == null) {
            errorMessage = ErrorMessage.UNAUTHORIZED;
        }

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", errorMessage.getStatus());
        body.put("type", errorMessage.getType());
        body.put("message", errorMessage.getMessage());
        body.put("code", "SECURITY_EXCEPTION");
        body.put("data", null);
        body.put("details", Map.of(
                "exception", authException.getClass().getSimpleName(),
                "path", request.getServletPath()
        ));

        response.setStatus(errorMessage.getStatus());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        objectMapper.writeValue(response.getOutputStream(), body);
    }
}