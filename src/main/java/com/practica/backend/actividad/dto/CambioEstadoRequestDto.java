package com.practica.backend.actividad.dto;

import com.practica.backend.actividad.EstadoActividad;
import jakarta.validation.constraints.NotNull;

public record CambioEstadoRequestDto(

        @NotNull(message = "El nuevo estado es obligatorio")
        EstadoActividad estado
) {
}
