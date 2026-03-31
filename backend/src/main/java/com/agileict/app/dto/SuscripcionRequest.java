package com.agileict.app.dto;

/*
 * DTO de entrada para crear una suscripción.
 *
 * Recibe solo los datos necesarios y el id de la empresa asociada.
 */
public class SuscripcionRequest {

    private String plan;
    private String fechaInicio;
    private String fechaFin;
    private String estado;
    private Long empresaId;

    public SuscripcionRequest() {
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }
}