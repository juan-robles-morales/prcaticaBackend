package com.practica.backend.cliente;

import com.practica.backend.actividad.TipoActividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByEstadoTrue();
    List<Cliente> findByEstadoFalse();
    boolean existsByIdentificacion(String identificacion);
}
