package com.agileict.app.service;

import com.agileict.app.model.PerfilProfesional;
import com.agileict.app.repository.PerfilProfesionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de perfiles profesionales.
 */
@Service
public class PerfilProfesionalService {

    private final PerfilProfesionalRepository perfilProfesionalRepository;

    public PerfilProfesionalService(PerfilProfesionalRepository perfilProfesionalRepository) {
        this.perfilProfesionalRepository = perfilProfesionalRepository;
    }

    public List<PerfilProfesional> getAllPerfiles() {
        return perfilProfesionalRepository.findAll();
    }

    public Optional<PerfilProfesional> getPerfilById(Long id) {
        return perfilProfesionalRepository.findById(id);
    }

    public PerfilProfesional savePerfil(PerfilProfesional perfilProfesional) {
        return perfilProfesionalRepository.save(perfilProfesional);
    }
}