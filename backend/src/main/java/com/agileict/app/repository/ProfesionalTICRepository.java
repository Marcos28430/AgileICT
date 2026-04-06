package com.agileict.app.repository;

import com.agileict.app.model.ProfesionalTIC;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad ProfesionalTIC.
 */
public interface ProfesionalTICRepository extends JpaRepository<ProfesionalTIC, Long> {
}