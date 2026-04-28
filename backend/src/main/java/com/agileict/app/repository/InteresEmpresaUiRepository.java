package com.agileict.app.repository;

import com.agileict.app.model.InteresEmpresaUi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InteresEmpresaUiRepository extends JpaRepository<InteresEmpresaUi, Long> {
    Optional<InteresEmpresaUi> findByEmpresa_IdEmpresaAndProfesionalTIC_IdProfesional(Long empresaId, Long profesionalId);

    List<InteresEmpresaUi> findByEmpresa_IdEmpresa(Long empresaId);
}
