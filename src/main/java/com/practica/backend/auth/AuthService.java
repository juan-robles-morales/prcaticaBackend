package com.practica.backend.auth;

import com.practica.backend.auth.dto.AuthResponseDTO;
import com.practica.backend.auth.dto.UsuarioLoginRequestDTO;
import com.practica.backend.auth.dto.UsuarioResponseDTO;
import com.practica.backend.auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional(readOnly = true)
    public AuthResponseDTO login(UsuarioLoginRequestDTO dto){
        Usuario user = userRepository.findByUsername(dto.username())
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new BadCredentialsException("Credenciales inválidas");   // mismo mensaje
        }

        String token = jwtService.generateToken(user);                  // aquí se genera
        return new AuthResponseDTO(token, toResponse(user));
    };

    private UsuarioResponseDTO toResponse(Usuario usuario){
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getRole()
        );
    }
}
