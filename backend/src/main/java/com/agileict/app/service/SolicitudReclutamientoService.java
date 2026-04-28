package com.agileict.app.service;

import com.agileict.app.dto.SolicitudReclutamientoRequest;
import com.agileict.app.model.Empresa;
import com.agileict.app.model.PerfilPuesto;
import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.model.SolicitudReclutamiento;
import com.agileict.app.repository.EmpresaRepository;
import com.agileict.app.repository.PerfilPuestoRepository;
import com.agileict.app.repository.ProfesionalTICRepository;
import com.agileict.app.repository.SolicitudReclutamientoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de solicitudes de reclutamiento.
 *
 * Aquí se centraliza la lógica de negocio necesaria para construir
 * y guardar una solicitud asociada a una empresa y a un perfil de puesto ya existentes.
 */
@Service
public class SolicitudReclutamientoService {

    private final SolicitudReclutamientoRepository solicitudReclutamientoRepository;
    private final EmpresaRepository empresaRepository;
    private final PerfilPuestoRepository perfilPuestoRepository;
    private final ProfesionalTICRepository profesionalTICRepository;

    public SolicitudReclutamientoService(
            SolicitudReclutamientoRepository solicitudReclutamientoRepository,
            EmpresaRepository empresaRepository,
            PerfilPuestoRepository perfilPuestoRepository,
            ProfesionalTICRepository profesionalTICRepository) {
        this.solicitudReclutamientoRepository = solicitudReclutamientoRepository;
        this.empresaRepository = empresaRepository;
        this.perfilPuestoRepository = perfilPuestoRepository;
        this.profesionalTICRepository = profesionalTICRepository;
    }

    /*
     * Devuelve todas las solicitudes registradas.
     */
    public List<SolicitudReclutamiento> getAllSolicitudes() {
        return solicitudReclutamientoRepository.findAll();
    }

    /*
     * Busca una solicitud por su identificador.
     */
    public Optional<SolicitudReclutamiento> getSolicitudById(Long id) {
        return solicitudReclutamientoRepository.findById(id);
    }

    /*
     * Construye y guarda una solicitud a partir de un DTO.
     *
     * Se buscan en base de datos:
     * - la empresa existente
     * - el perfil de puesto existente
     *
     * y luego se genera la entidad SolicitudReclutamiento completa.
     */
    public SolicitudReclutamiento saveSolicitud(SolicitudReclutamientoRequest request) {

        Empresa empresaExistente = empresaRepository.findById(request.getEmpresaId())
                .orElseThrow(() -> new RuntimeException("No existe la empresa indicada"));

        PerfilPuesto perfilPuestoExistente = perfilPuestoRepository.findById(request.getPerfilPuestoId())
                .orElseThrow(() -> new RuntimeException("No existe el perfil de puesto indicado"));

        ProfesionalTIC profesionalDestino = profesionalTICRepository.findById(request.getProfesionalId())
            .orElseThrow(() -> new RuntimeException("No existe el profesional indicado"));

        SolicitudReclutamiento solicitud = new SolicitudReclutamiento();
        solicitud.setFechaSolicitud(request.getFechaSolicitud());
        solicitud.setEstado(request.getEstado());
        solicitud.setObservaciones(request.getObservaciones());
        solicitud.setEmpresa(empresaExistente);
        solicitud.setPerfilPuesto(perfilPuestoExistente);
        solicitud.setProfesionalDestino(profesionalDestino);

        return solicitudReclutamientoRepository.save(solicitud);
    }
}