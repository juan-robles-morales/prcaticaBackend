package com.practica.backend.contacto.dto;

import jakarta.validation.constraints.*;

public record ContactoRequestDto(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotBlank(message ="El cargoes obligatorio")
        String cargo,

        @NotBlank(message ="El correo obligatorio")
        @Email(message = "Ingrese un correo valido")
        String correo,

        @Size(min = 10 , max = 10 , message ="Ingreese un telefono valido")
        @Pattern(regexp = "^\\d{10}$")
        String telefono,

        @NotNull
        long clienteId
) {
}
