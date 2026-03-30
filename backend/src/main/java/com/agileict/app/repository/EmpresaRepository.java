package com.agileict.app.repository;

import com.agileict.app.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositorio de acceso a datos para la entidad Empresa.
 *
 * Al extender JpaRepository, Spring genera automáticamente
 * operaciones básicas como guardar, listar, buscar por id o borrar.
 */
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}