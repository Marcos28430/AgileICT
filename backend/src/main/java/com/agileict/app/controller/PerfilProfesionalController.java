package com.agileict.app.controller;

import com.agileict.app.model.PerfilProfesional;
import com.agileict.app.service.PerfilProfesionalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre perfiles profesionales.
 */
@RestController
@RequestMapping("/api/perfiles-profesionales")
public class PerfilProfesionalController {

    private final PerfilProfesionalService perfilProfesionalService;

    public PerfilProfesionalController(PerfilProfesionalService perfilProfesionalService) {
        this.perfilProfesionalService = perfilProfesionalService;
    }

    @GetMapping
    public List<PerfilProfesional> getAllPerfiles() {
        return perfilProfesionalService.getAllPerfiles();
    }

    @GetMapping("/{id}")
    public Optional<PerfilProfesional> getPerfilById(@PathVariable Long id) {
        return perfilProfesionalService.getPerfilById(id);
    }

    @PostMapping
    public PerfilProfesional createPerfil(@RequestBody PerfilProfesional perfilProfesional) {
        return perfilProfesionalService.savePerfil(perfilProfesional);
    }
}