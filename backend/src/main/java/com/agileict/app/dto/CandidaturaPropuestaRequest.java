package com.agileict.app.dto;

public class CandidaturaPropuestaRequest {
    private Long solicitudId;
    private Long profesionalId;
    private String fechaCandidatura;
    private String estado;
    private String comentarios;

    public CandidaturaPropuestaRequest() {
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
}
