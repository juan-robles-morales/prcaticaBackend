package com.practica.backend.contacto;

import com.practica.backend.actividad.TipoActividad;
import com.practica.backend.cliente.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long> {
    List<Contacto> findByClienteId(long clienteId);
    boolean existsByClienteId(Long clienteId);
    long countByClienteId(long clienteId);
}
