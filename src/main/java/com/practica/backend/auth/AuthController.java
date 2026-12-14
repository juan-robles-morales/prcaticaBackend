package com.practica.backend.auth;

import com.practica.backend.auth.dto.AuthResponseDTO;
import com.practica.backend.auth.dto.UsuarioLoginRequestDTO;
import com.practica.backend.auth.dto.UsuarioResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody UsuarioLoginRequestDTO dto) {
        return ResponseEntity.ok(service.login(dto));
    }

}
