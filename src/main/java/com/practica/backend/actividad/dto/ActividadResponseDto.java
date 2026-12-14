package com.practica.backend.actividad.dto;

import com.practica.backend.actividad.EstadoActividad;
import com.practica.backend.actividad.TipoActividad;

import java.util.Date;

public record ActividadResponseDto(
         long id,
         TipoActividad tipo,
         String descripcion,
         Date fecha,
         EstadoActividad estado,
         Long clienteId,
         String clienteNombre
) {
}
