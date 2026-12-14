package com.practica.backend.cliente;

import com.practica.backend.actividad.ActividadRepository;
import com.practica.backend.actividad.dto.ActividadResponseDto;
import com.practica.backend.cliente.dto.ClienteRequestDto;
import com.practica.backend.cliente.dto.ClienteResponseDto;
import com.practica.backend.contacto.Contacto;
import com.practica.backend.contacto.ContactoRepository;
import com.practica.backend.contacto.dto.ContactoClienteResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ClienteService {

    private ClienteRepository clienteRepository;
    private ContactoRepository contactoRepository;
    private ActividadRepository actividadRepository;

    @Transactional
    public ClienteResponseDto save(ClienteRequestDto dto) {
        if (clienteRepository.existsByIdentificacion(dto.identificacion())) {
            throw new IllegalStateException("Ya existe un cliente con la identificación: " + dto.identificacion());
        }
        Cliente c = new Cliente();
        c.setNombre(dto.nombre());
        c.setIdentificacion(dto.identificacion());
        c.setCorreo(dto.correo());
        c.setDireccion(dto.direccion());
        dto.contactos().forEach(cDto -> {
            Contacto contacto = new Contacto();
            contacto.setNombre(cDto.nombre());
            contacto.setCargo(cDto.cargo());
            contacto.setCorreo(cDto.correo());
            contacto.setTelefono(cDto.telefono());
            contacto.setCliente(c); // Enlace obligatorio con el padre
            c.getContactos().add(contacto);
        });

        return toResponse(clienteRepository.save(c));
    }

    @Transactional
    public ClienteResponseDto actualizar(Long id, ClienteRequestDto dto) {

        Cliente c = clienteRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));
        c.setNombre(dto.nombre());
        c.setIdentificacion(dto.identificacion());
        c.setCorreo(dto.correo());
        c.setDireccion(dto.direccion());
        return toResponse(clienteRepository.save(c));

    }

    @Transactional(readOnly = true)
    public ClienteResponseDto findById(Long id) {
        return clienteRepository.findById(id).
        map(this::toResponse).orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con id: " + id));
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDto> findAll() {
        return clienteRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

        boolean tieneRelaciones = contactoRepository.existsByClienteId(id)
                || actividadRepository.existsByClienteId(id);

        if (tieneRelaciones) {
            throw new IllegalStateException(
                    "No se puede eliminar el cliente porque tiene registros asociados. Solo puede desactivarlo."+
                            "\n Actividades: " + actividadRepository.countByClienteId(id) +
                            "\n Contactos: " + contactoRepository.countByClienteId(id)
            );
        }

        clienteRepository.delete(cliente);
    }

    private ClienteResponseDto toResponse(Cliente entity) {
        List<ContactoClienteResponseDto> contactos = entity.getContactos().stream()
                .map(c -> new ContactoClienteResponseDto(
                        c.getId(),
                        c.getNombre(),
                        c.getCargo(),
                        c.getCorreo(),
                        c.getTelefono()))
                .toList();

        List<ActividadResponseDto> actividades = entity.getActividades().stream()
                .map(a -> new ActividadResponseDto(
                        a.getId(),
                        a.getTipo(),
                        a.getDescripcion(),
                        a.getFecha(),
                        a.getEstado(),
                        a.getCliente().getId(),
                        a.getCliente().getNombre()))
                .toList();

        return new ClienteResponseDto(
                entity.getId(),
                entity.getNombre(),
                entity.getIdentificacion(),
                entity.getCorreo(),
                entity.getDireccion(),
                contactos,
                actividades,
                entity.isEstado()
        );
    }
}
