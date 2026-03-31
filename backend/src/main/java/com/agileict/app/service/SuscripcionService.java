package com.agileict.app.service;

import com.agileict.app.dto.SuscripcionRequest;
import com.agileict.app.model.Empresa;
import com.agileict.app.model.Suscripcion;
import com.agileict.app.repository.EmpresaRepository;
import com.agileict.app.repository.SuscripcionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de suscripciones.
 *
 * Se encarga de construir la entidad Suscripcion a partir de un DTO
 * y asociarla a una empresa existente.
 */
@Service
public class SuscripcionService {

    private final SuscripcionRepository suscripcionRepository;
    private final EmpresaRepository empresaRepository;

    public SuscripcionService(SuscripcionRepository suscripcionRepository,
                              EmpresaRepository empresaRepository) {
        this.suscripcionRepository = suscripcionRepository;
        this.empresaRepository = empresaRepository;
    }

    public List<Suscripcion> getAllSuscripciones() {
        return suscripcionRepository.findAll();
    }

    public Optional<Suscripcion> getSuscripcionById(Long id) {
        return suscripcionRepository.findById(id);
    }

    public Suscripcion saveSuscripcion(SuscripcionRequest request) {
        Empresa empresaExistente = empresaRepository.findById(request.getEmpresaId())
                .orElseThrow(() -> new RuntimeException("No existe la empresa indicada"));

        Suscripcion suscripcion = new Suscripcion();
        suscripcion.setPlan(request.getPlan());
        suscripcion.setFechaInicio(request.getFechaInicio());
        suscripcion.setFechaFin(request.getFechaFin());
        suscripcion.setEstado(request.getEstado());
        suscripcion.setEmpresa(empresaExistente);

        return suscripcionRepository.save(suscripcion);
    }
}