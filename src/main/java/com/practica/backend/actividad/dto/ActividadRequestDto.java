package com.practica.backend.actividad.dto;

import com.practica.backend.actividad.EstadoActividad;
import com.practica.backend.actividad.TipoActividad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public record ActividadRequestDto(
        @NotNull
        Long idCliente,

        @NotBlank (message = "Elija un tipo valido")
        TipoActividad tipo,

        @NotBlank (message = "Ingrese una descripcion valida")
        String descripcion,

        @NotNull @NotBlank @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        Date fecha,

        @NotBlank
        EstadoActividad estadoActividad
) {
}
