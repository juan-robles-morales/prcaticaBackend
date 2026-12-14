package com.practica.backend.auth.dto;

public record AuthResponseDTO(
        String token, UsuarioResponseDTO usuario
) {
}
