package com.agileict.app.repository;

import com.agileict.app.model.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad Suscripcion.
 */
public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {
}