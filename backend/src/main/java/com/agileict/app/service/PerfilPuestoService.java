package com.agileict.app.service;

import com.agileict.app.model.PerfilPuesto;
import com.agileict.app.repository.PerfilPuestoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de perfiles de puesto.
 */
@Service
public class PerfilPuestoService {

    private final PerfilPuestoRepository perfilPuestoRepository;

    public PerfilPuestoService(PerfilPuestoRepository perfilPuestoRepository) {
        this.perfilPuestoRepository = perfilPuestoRepository;
    }

    public List<PerfilPuesto> getAllPerfilesPuesto() {
        return perfilPuestoRepository.findAll();
    }

    public Optional<PerfilPuesto> getPerfilPuestoById(Long id) {
        return perfilPuestoRepository.findById(id);
    }

    public PerfilPuesto savePerfilPuesto(PerfilPuesto perfilPuesto) {
        return perfilPuestoRepository.save(perfilPuesto);
    }
}