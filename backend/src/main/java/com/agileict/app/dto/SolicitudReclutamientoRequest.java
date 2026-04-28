package com.agileict.app.dto;

public class SolicitudReclutamientoRequest {
    private Long empresaId;
    private Long perfilPuestoId;
    private Long profesionalId;
    private String fechaSolicitud;
    private String estado;
    private String observaciones;

    public SolicitudReclutamientoRequest() {
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }

    public Long getPerfilPuestoId() {
        return perfilPuestoId;
    }

    public void setPerfilPuestoId(Long perfilPuestoId) {
        this.perfilPuestoId = perfilPuestoId;
    }

    public Long getProfesionalId() {
        return profesionalId;
    }

    public void setProfesionalId(Long profesionalId) {
        this.profesionalId = profesionalId;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
