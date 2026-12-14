package com.practica.backend.cliente.dto;

import com.practica.backend.contacto.dto.ContactoRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public record ClienteRequestDto(
         @NotBlank(message = "")
         String nombre,

         @NotBlank(message = "La identificación es obligatoria")
         @Pattern(
                 regexp = "^(\\d{10}|\\d{13})$",
                 message = "La identificación debe ser una cédula (10 dígitos) o RUC (13 dígitos)"
         )
         String identificacion,

         @NotBlank(message = "El correo no debe estar vacio")
         @Email
         String correo,

         @NotBlank(message = "La dirección no puede estar vacia")
         String direccion,

         @NotEmpty(message = "El cliente debe tener al menos un contacto")
         @Valid // Sin esto, Spring NO valida los campos internos de cada ContactoRequestDTO
         List<ContactoRequestDto> contactos
) {
}
