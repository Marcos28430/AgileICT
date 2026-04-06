package com.agileict.app.model;

import jakarta.persistence.*;

/*
 * Entidad que representa una candidatura propuesta por la plataforma
 * para una solicitud de reclutamiento concreta.
 *
 * Esta clase conecta a un profesional TIC con una solicitud
 * y permite almacenar el estado de la candidatura.
 */
@Entity
public class CandidaturaPropuesta {

    /*
     * Identificador interno técnico de la candidatura.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCandidatura;

    /*
     * Fecha en la que se propone o registra la candidatura.
     * Se mantiene como texto simple para simplificar el MVP.
     */
    @Column(nullable = false)
    private String fechaCandidatura;

    /*
     * Estado actual de la candidatura.
     * Ejemplo: PROPUESTA, EN_REVISION, ACEPTADA, RECHAZADA.
     */
    @Column(nullable = false)
    private String estado;

    /*
     * Comentarios adicionales sobre la candidatura.
     */
    @Column(nullable = true)
    private String comentarios;

    /*
     * Solicitud de reclutamiento a la que pertenece la candidatura.
     * Una solicitud puede tener varias candidaturas.
     */
    @ManyToOne
    @JoinColumn(name = "solicitud_id", nullable = false)
    private SolicitudReclutamiento solicitudReclutamiento;

    /*
     * Profesional TIC propuesto para esa solicitud.
     * Un profesional puede aparecer en varias candidaturas.
     */
    @ManyToOne
    @JoinColumn(name = "profesional_id", nullable = false)
    private ProfesionalTIC profesionalTIC;

    public CandidaturaPropuesta() {
    }

    public Long getIdCandidatura() {
        return idCandidatura;
    }

    public void setIdCandidatura(Long idCandidatura) {
        this.idCandidatura = idCandidatura;
    }

    public String getFechaCandidatura() {
        return fechaCandidatura;
    }

    public void setFechaCandidatura(String fechaCandidatura) {
        this.fechaCandidatura = fechaCandidatura;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public SolicitudReclutamiento getSolicitudReclutamiento() {
        return solicitudReclutamiento;
    }

    public void setSolicitudReclutamiento(SolicitudReclutamiento solicitudReclutamiento) {
        this.solicitudReclutamiento = solicitudReclutamiento;
    }

    public ProfesionalTIC getProfesionalTIC() {
        return profesionalTIC;
    }

    public void setProfesionalTIC(ProfesionalTIC profesionalTIC) {
        this.profesionalTIC = profesionalTIC;
    }
}