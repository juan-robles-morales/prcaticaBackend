package com.practica.backend.actividad;

import com.practica.backend.actividad.dto.ActividadRequestDto;
import com.practica.backend.actividad.dto.ActividadResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/actividades")
@RequiredArgsConstructor
public class ActividadController {

    private ActividadService service;

    @GetMapping
    public ResponseEntity<List<ActividadResponseDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActividadResponseDto> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ActividadResponseDto> create(@RequestBody ActividadRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActividadResponseDto> update(@PathVariable long id, @RequestBody ActividadRequestDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
