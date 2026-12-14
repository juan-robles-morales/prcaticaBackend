package com.practica.backend.cliente.dto;

import com.practica.backend.actividad.dto.ActividadResponseDto;
import com.practica.backend.contacto.dto.ContactoClienteResponseDto;

import java.util.List;

public record ClienteResponseDto (
         long id,
         String nombre,
         String identificacion,
         String correo,
         String direccion,
         List<ContactoClienteResponseDto> contactos,
         List<ActividadResponseDto> actividades,
         boolean estado
) {
}
