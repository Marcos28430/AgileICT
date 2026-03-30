package com.agileict.app.repository;

import com.agileict.app.model.PerfilProfesional;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad PerfilProfesional.
 */
public interface PerfilProfesionalRepository extends JpaRepository<PerfilProfesional, Long> {
}