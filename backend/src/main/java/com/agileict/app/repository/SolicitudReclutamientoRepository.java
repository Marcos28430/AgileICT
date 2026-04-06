package com.agileict.app.repository;

import com.agileict.app.model.SolicitudReclutamiento;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad SolicitudReclutamiento.
 */
public interface SolicitudReclutamientoRepository extends JpaRepository<SolicitudReclutamiento, Long> {
}