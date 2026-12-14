package com.practica.backend.actividad;

import com.practica.backend.actividad.dto.ActividadRequestDto;
import com.practica.backend.actividad.dto.ActividadResponseDto;
import com.practica.backend.cliente.Cliente;
import com.practica.backend.cliente.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActividadService {
    private final ActividadRepository actividadRepository;
    private final ClienteRepository clienteRepository;

    @Transactional
    public ActividadResponseDto create(ActividadRequestDto dto) {

        Cliente cliente = clienteRepository.findById(dto.idCliente())
                .orElseThrow(() ->
                        new EntityNotFoundException("Cliente no encontrado con id: " + dto.idCliente()));

        Actividad a = new Actividad();
        a.setDescripcion(dto.descripcion());
        a.setFecha(dto.fecha());
        a.setEstado(dto.estadoActividad());
        a.setTipo(dto.tipo());
        a.setCliente(cliente);
        return toResponse(actividadRepository.save(a));
    }

    @Transactional
    public ActividadResponseDto update(long id, ActividadRequestDto dto) {

        Actividad a = actividadRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Actividad no encontrada con id: " + id));

        Cliente cliente = clienteRepository.findById(dto.idCliente())
                .orElseThrow(() ->
                        new EntityNotFoundException("Cliente no encontrado con id: " + dto.idCliente()));

        a.setDescripcion(dto.descripcion());
        a.setFecha(dto.fecha());
        a.setEstado(dto.estadoActividad());
        a.setTipo(dto.tipo());
        a.setCliente(cliente);
        return toResponse(actividadRepository.save(a));
    }

    @Transactional(readOnly = true)
    public List<ActividadResponseDto> findByTipo(TipoActividad tipo) {
        return actividadRepository.findByTipo(tipo).stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ActividadResponseDto> findByEstado(EstadoActividad estado) {
        return actividadRepository.findByEstado(estado).stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<ActividadResponseDto> findByClienteId(Long id) {
        return actividadRepository.findByClienteId(id).stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ActividadResponseDto findById(Long id) {
        Actividad actividad = actividadRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Actividad no encontrada con id: " + id));;
        return toResponse(actividad);
    }

    @Transactional(readOnly = true)
    public List<ActividadResponseDto> findAll() {
        return actividadRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public void delete(long id) {
        actividadRepository.deleteById(id);
    }


    public ActividadResponseDto toResponse(Actividad a) {
        return new ActividadResponseDto(
                a.getId(),
                a.getTipo(),
                a.getDescripcion(),
                a.getFecha(),
                a.getEstado(),
                a.getCliente().getId(),
                a.getCliente().getNombre()
        );
    }
}
