package com.practica.backend.contacto;


import com.practica.backend.actividad.ActividadService;
import com.practica.backend.actividad.dto.ActividadRequestDto;
import com.practica.backend.actividad.dto.ActividadResponseDto;
import com.practica.backend.contacto.dto.ContactoRequestDto;
import com.practica.backend.contacto.dto.ContactoResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/contacto")
@RequiredArgsConstructor
public class ContactoController {

    private ContactoService service;

    @GetMapping
    public ResponseEntity<List<ContactoResponseDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactoResponseDto> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ContactoResponseDto> create(@RequestBody ContactoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactoResponseDto> update(@PathVariable long id, @RequestBody ContactoRequestDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
