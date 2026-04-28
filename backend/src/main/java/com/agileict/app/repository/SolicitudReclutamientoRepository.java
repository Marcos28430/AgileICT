package com.agileict.app.repository;

import com.agileict.app.model.SolicitudReclutamiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*
 * Repositorio de acceso a datos para la entidad SolicitudReclutamiento.
 */
public interface SolicitudReclutamientoRepository extends JpaRepository<SolicitudReclutamiento, Long> {
	List<SolicitudReclutamiento> findByProfesionalDestino_IdProfesionalAndEstadoIgnoreCase(Long idProfesional,
																						   String estado);

	List<SolicitudReclutamiento> findByEmpresa_IdEmpresaAndEstadoIgnoreCase(Long idEmpresa, String estado);
}