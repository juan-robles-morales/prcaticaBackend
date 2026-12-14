package com.practica.backend.contacto.dto;

public record ContactoClienteResponseDto(
        long id,
        String nombre,
        String cargo,
        String correo,
        String telefono
){
}
