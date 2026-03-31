package com.agileict.app.repository;

import com.agileict.app.model.CandidaturaPropuesta;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad CandidaturaPropuesta.
 */
public interface CandidaturaPropuestaRepository extends JpaRepository<CandidaturaPropuesta, Long> {
}