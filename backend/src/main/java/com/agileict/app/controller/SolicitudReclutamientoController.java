package com.agileict.app.controller;

import com.agileict.app.dto.SolicitudReclutamientoRequest;
import com.agileict.app.model.SolicitudReclutamiento;
import com.agileict.app.service.SolicitudReclutamientoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre solicitudes de reclutamiento.
 */
@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudReclutamientoController {

    private final SolicitudReclutamientoService solicitudReclutamientoService;

    public SolicitudReclutamientoController(SolicitudReclutamientoService solicitudReclutamientoService) {
        this.solicitudReclutamientoService = solicitudReclutamientoService;
    }

    @GetMapping
    public List<SolicitudReclutamiento> getAllSolicitudes() {
        return solicitudReclutamientoService.getAllSolicitudes();
    }

    @GetMapping("/{id}")
    public Optional<SolicitudReclutamiento> getSolicitudById(@PathVariable Long id) {
        return solicitudReclutamientoService.getSolicitudById(id);
    }

    /*
     * POST /api/solicitudes
     *
     * Recibe un DTO sencillo con los ids de empresa y perfil de puesto,
     * y delega en el service la construcción completa de la entidad.
     */
    @PostMapping
    public SolicitudReclutamiento createSolicitud(@RequestBody SolicitudReclutamientoRequest request) {
        return solicitudReclutamientoService.saveSolicitud(request);
    }
}