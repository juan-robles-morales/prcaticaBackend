package com.practica.backend.contacto;

import com.practica.backend.cliente.Cliente;
import com.practica.backend.cliente.ClienteRepository;
import com.practica.backend.contacto.dto.ContactoRequestDto;
import com.practica.backend.contacto.dto.ContactoResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactoService {
    private final ContactoRepository contactoRepository;
    private final ClienteRepository clienteRepository;

    @Transactional(readOnly = true)
    public List<ContactoResponseDto> findAll() {
        return contactoRepository.findAll().stream()
        .map(this::toResponse).toList();
    }

    @Transactional
    public ContactoResponseDto getById(Long id) {
        return contactoRepository.findById(id).map(this::toResponse).orElse(null);
    }

    @Transactional
    public ContactoResponseDto create(ContactoRequestDto dto) {
        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));
        Contacto contacto = new Contacto();
        contacto.setCliente(cliente);
        contacto.setNombre(dto.nombre());
        contacto.setCorreo(dto.correo());
        contacto.setTelefono(dto.telefono());
        contacto.setCargo(dto.cargo());

        return toResponse(contactoRepository.save(contacto));
    }

    @Transactional
    public ContactoResponseDto update(long id, ContactoRequestDto dto) {

        Contacto contacto = contactoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contacto no encontrado"));

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));

        contacto.setCliente(cliente);
        contacto.setNombre(dto.nombre());
        contacto.setCorreo(dto.correo());
        contacto.setTelefono(dto.telefono());
        contacto.setCargo(dto.cargo());

        return toResponse(contactoRepository.save(contacto));
    }

    @Transactional
    public void delete(long id) {
        contactoRepository.deleteById(id);
    }

    private ContactoResponseDto toResponse(Contacto c){
        return new ContactoResponseDto(
                c.getId(),
                c.getNombre(),
                c.getCargo(),
                c.getCorreo(),
                c.getTelefono(),
                c.getCliente().getId(),
                c.getCliente().getNombre()
        );
    }
}
