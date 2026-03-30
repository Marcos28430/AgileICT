package com.agileict.app.service;

import com.agileict.app.model.Empresa;
import com.agileict.app.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio de Empresa.
 *
 * Aquí se centraliza la lógica de aplicación relacionada con empresas.
 * Aunque de momento sea sencilla, esta capa permite mantener una arquitectura limpia:
 *
 * Controller -> Service -> Repository
 */
@Service
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    /*
     * Inyección del repositorio mediante constructor.
     */
    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    /*
     * Devuelve todas las empresas registradas en el sistema.
     */
    public List<Empresa> getAllEmpresas() {
        return empresaRepository.findAll();
    }

    /*
     * Busca una empresa por su identificador interno.
     */
    public Optional<Empresa> getEmpresaById(Long id) {
        return empresaRepository.findById(id);
    }

    /*
     * Guarda una empresa nueva o actualiza una ya existente.
     */
    public Empresa saveEmpresa(Empresa empresa) {
        return empresaRepository.save(empresa);
    }
}