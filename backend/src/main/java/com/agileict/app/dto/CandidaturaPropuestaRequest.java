package com.agileict.app.dto;

/*
 * DTO de entrada para crear una candidatura propuesta.
 *
 * Recibe los datos básicos de la candidatura y los ids
 * de la solicitud y del profesional asociados.
 */
public class CandidaturaPropuestaRequest {

    private String fechaCandidatura;
    private String estado;
    private String comentarios;
    private Long solicitudId;
    private Long profesionalId;

    public CandidaturaPropuestaRequest() {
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

    public Long getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(Long solicitudId) {
        this.solicitudId = solicitudId;
    }

    public Long getProfesionalId() {
        return profesionalId;
    }

    public void setProfesionalId(Long profesionalId) {
        this.profesionalId = profesionalId;
    }
}