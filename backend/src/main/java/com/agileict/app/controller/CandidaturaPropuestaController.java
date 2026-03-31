package com.agileict.app.controller;

import com.agileict.app.dto.CandidaturaPropuestaRequest;
import com.agileict.app.model.CandidaturaPropuesta;
import com.agileict.app.service.CandidaturaPropuestaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para operaciones HTTP sobre candidaturas propuestas.
 */
@RestController
@RequestMapping("/api/candidaturas")
public class CandidaturaPropuestaController {

    private final CandidaturaPropuestaService candidaturaPropuestaService;

    public CandidaturaPropuestaController(CandidaturaPropuestaService candidaturaPropuestaService) {
        this.candidaturaPropuestaService = candidaturaPropuestaService;
    }

    @GetMapping
    public List<CandidaturaPropuesta> getAllCandidaturas() {
        return candidaturaPropuestaService.getAllCandidaturas();
    }

    @GetMapping("/{id}")
    public Optional<CandidaturaPropuesta> getCandidaturaById(@PathVariable Long id) {
        return candidaturaPropuestaService.getCandidaturaById(id);
    }

    @PostMapping
    public CandidaturaPropuesta createCandidatura(@RequestBody CandidaturaPropuestaRequest request) {
        return candidaturaPropuestaService.saveCandidatura(request);
    }
}