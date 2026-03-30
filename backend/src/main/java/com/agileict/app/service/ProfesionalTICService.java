package com.agileict.app.service;

import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.repository.ProfesionalTICRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de profesionales TIC.
 */
@Service
public class ProfesionalTICService {

    private final ProfesionalTICRepository profesionalTICRepository;

    public ProfesionalTICService(ProfesionalTICRepository profesionalTICRepository) {
        this.profesionalTICRepository = profesionalTICRepository;
    }

    public List<ProfesionalTIC> getAllProfesionales() {
        return profesionalTICRepository.findAll();
    }

    public Optional<ProfesionalTIC> getProfesionalById(Long id) {
        return profesionalTICRepository.findById(id);
    }

    public ProfesionalTIC saveProfesional(ProfesionalTIC profesionalTIC) {
        return profesionalTICRepository.save(profesionalTIC);
    }
}