package com.agileict.app.service;

import com.agileict.app.dto.CandidaturaPropuestaRequest;
import com.agileict.app.model.CandidaturaPropuesta;
import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.model.SolicitudReclutamiento;
import com.agileict.app.repository.CandidaturaPropuestaRepository;
import com.agileict.app.repository.ProfesionalTICRepository;
import com.agileict.app.repository.SolicitudReclutamientoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Capa de servicio para la gestión de candidaturas propuestas.
 *
 * Construye la entidad CandidaturaPropuesta a partir de un DTO
 * y la asocia a una solicitud existente y a un profesional existente.
 */
@Service
public class CandidaturaPropuestaService {

    private final CandidaturaPropuestaRepository candidaturaPropuestaRepository;
    private final SolicitudReclutamientoRepository solicitudReclutamientoRepository;
    private final ProfesionalTICRepository profesionalTICRepository;

    public CandidaturaPropuestaService(
            CandidaturaPropuestaRepository candidaturaPropuestaRepository,
            SolicitudReclutamientoRepository solicitudReclutamientoRepository,
            ProfesionalTICRepository profesionalTICRepository) {
        this.candidaturaPropuestaRepository = candidaturaPropuestaRepository;
        this.solicitudReclutamientoRepository = solicitudReclutamientoRepository;
        this.profesionalTICRepository = profesionalTICRepository;
    }

    public List<CandidaturaPropuesta> getAllCandidaturas() {
        return candidaturaPropuestaRepository.findAll();
    }

    public Optional<CandidaturaPropuesta> getCandidaturaById(Long id) {
        return candidaturaPropuestaRepository.findById(id);
    }

    public CandidaturaPropuesta saveCandidatura(CandidaturaPropuestaRequest request) {

        SolicitudReclutamiento solicitudExistente = solicitudReclutamientoRepository.findById(request.getSolicitudId())
                .orElseThrow(() -> new RuntimeException("No existe la solicitud indicada"));

        ProfesionalTIC profesionalExistente = profesionalTICRepository.findById(request.getProfesionalId())
                .orElseThrow(() -> new RuntimeException("No existe el profesional indicado"));

        CandidaturaPropuesta candidatura = new CandidaturaPropuesta();
        candidatura.setFechaCandidatura(request.getFechaCandidatura());
        candidatura.setEstado(request.getEstado());
        candidatura.setComentarios(request.getComentarios());
        candidatura.setSolicitudReclutamiento(solicitudExistente);
        candidatura.setProfesionalTIC(profesionalExistente);

        return candidaturaPropuestaRepository.save(candidatura);
    }
}