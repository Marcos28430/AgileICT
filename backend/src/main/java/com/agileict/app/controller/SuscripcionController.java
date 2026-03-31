package com.agileict.app.controller;

import com.agileict.app.dto.SuscripcionRequest;
import com.agileict.app.model.Suscripcion;
import com.agileict.app.service.SuscripcionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre suscripciones.
 */
@RestController
@RequestMapping("/api/suscripciones")
public class SuscripcionController {

    private final SuscripcionService suscripcionService;

    public SuscripcionController(SuscripcionService suscripcionService) {
        this.suscripcionService = suscripcionService;
    }

    @GetMapping
    public List<Suscripcion> getAllSuscripciones() {
        return suscripcionService.getAllSuscripciones();
    }

    @GetMapping("/{id}")
    public Optional<Suscripcion> getSuscripcionById(@PathVariable Long id) {
        return suscripcionService.getSuscripcionById(id);
    }

    @PostMapping
    public Suscripcion createSuscripcion(@RequestBody SuscripcionRequest request) {
        return suscripcionService.saveSuscripcion(request);
    }
}