package com.agileict.app.repository;

import com.agileict.app.model.PerfilPuesto;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad PerfilPuesto.
 */
public interface PerfilPuestoRepository extends JpaRepository<PerfilPuesto, Long> {
}