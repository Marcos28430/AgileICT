package com.agileict.app.controller;

import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.service.ProfesionalTICService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre profesionales TIC.
 */
@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalTICController {

    private final ProfesionalTICService profesionalTICService;

    public ProfesionalTICController(ProfesionalTICService profesionalTICService) {
        this.profesionalTICService = profesionalTICService;
    }

    @GetMapping
    public List<ProfesionalTIC> getAllProfesionales() {
        return profesionalTICService.getAllProfesionales();
    }

    @GetMapping("/{id}")
    public Optional<ProfesionalTIC> getProfesionalById(@PathVariable Long id) {
        return profesionalTICService.getProfesionalById(id);
    }

    @PostMapping
    public ProfesionalTIC createProfesional(@RequestBody ProfesionalTIC profesionalTIC) {
        return profesionalTICService.saveProfesional(profesionalTIC);
    }
}