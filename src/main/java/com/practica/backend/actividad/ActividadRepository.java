package com.practica.backend.actividad;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    Boolean existsByClienteId(long clienteId);
    long countByClienteId(long clienteId);
    List<Actividad> findByClienteId(long clienteId);
    List<Actividad> findByClienteIdAndTipo(long clienteId, TipoActividad tipo);
    List<Actividad> findByTipo(TipoActividad tipo);
    List<Actividad> findByEstado(EstadoActividad estado);
}
