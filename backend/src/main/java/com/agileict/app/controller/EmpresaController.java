package com.agileict.app.controller;

import com.agileict.app.model.Empresa;
import com.agileict.app.service.EmpresaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*
 * Controlador REST para gestionar operaciones HTTP sobre empresas.
 *
 * Expone endpoints básicos para:
 * - listar empresas
 * - consultar una empresa concreta
 * - crear una empresa
 */
@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    /*
     * Inyección del servicio por constructor.
     */
    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    /*
     * GET /api/empresas
     *
     * Devuelve la lista completa de empresas.
     */
    @GetMapping
    public List<Empresa> getAllEmpresas() {
        return empresaService.getAllEmpresas();
    }

    /*
     * GET /api/empresas/{id}
     *
     * Devuelve una empresa concreta según su id.
     */
    @GetMapping("/{id}")
    public Optional<Empresa> getEmpresaById(@PathVariable Long id) {
        return empresaService.getEmpresaById(id);
    }

    /*
     * POST /api/empresas
     *
     * Crea una nueva empresa a partir de un JSON enviado en el body.
     */
    @PostMapping
    public Empresa createEmpresa(@RequestBody Empresa empresa) {
        return empresaService.saveEmpresa(empresa);
    }
}