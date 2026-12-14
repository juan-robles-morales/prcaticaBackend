package com.practica.backend.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioLoginRequestDTO(
        @NotBlank String username,
        @NotBlank @Size(min = 8) String password
) {
}
