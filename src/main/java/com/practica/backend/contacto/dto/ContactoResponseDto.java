package com.practica.backend.contacto.dto;

public record ContactoResponseDto(
         long id,
         String nombre,
         String cargo,
         String correo,
         String telefono,
         long clienteId,
         String cliente
) {
}
