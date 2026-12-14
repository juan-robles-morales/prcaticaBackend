package com.practica.backend.auth.dto;

import com.practica.backend.auth.Role;

public record UsuarioResponseDTO(
        long user,
        String userName,
        Role role
) {}
