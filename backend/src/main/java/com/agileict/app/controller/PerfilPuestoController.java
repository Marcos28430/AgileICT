package com.agileict.app.controller;

import com.agileict.app.model.PerfilPuesto;
import com.agileict.app.service.PerfilPuestoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre perfiles de puesto.
 */
@RestController
@RequestMapping("/api/perfiles-puesto")
public class PerfilPuestoController {

    private final PerfilPuestoService perfilPuestoService;

    public PerfilPuestoController(PerfilPuestoService perfilPuestoService) {
        this.perfilPuestoService = perfilPuestoService;
    }

    @GetMapping
    public List<PerfilPuesto> getAllPerfilesPuesto() {
        return perfilPuestoService.getAllPerfilesPuesto();
    }

    @GetMapping("/{id}")
    public Optional<PerfilPuesto> getPerfilPuestoById(@PathVariable Long id) {
        return perfilPuestoService.getPerfilPuestoById(id);
    }

    @PostMapping
    public PerfilPuesto createPerfilPuesto(@RequestBody PerfilPuesto perfilPuesto) {
        return perfilPuestoService.savePerfilPuesto(perfilPuesto);
    }
}