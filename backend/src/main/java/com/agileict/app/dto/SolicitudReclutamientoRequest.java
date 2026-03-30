package com.agileict.app.dto;

/*
 * DTO de entrada para crear una solicitud de reclutamiento.
 *
 * En vez de recibir objetos completos de Empresa y PerfilPuesto,
 * este DTO recibe solo los datos necesarios para construir la solicitud:
 * - fecha
 * - estado
 * - observaciones
 * - id de la empresa
 * - id del perfil de puesto
 *
 * Esto simplifica la API y evita problemas de serialización
 * o de entidades no gestionadas por JPA.
 */
public class SolicitudReclutamientoRequest {

    private String fechaSolicitud;
    private String estado;
    private String observaciones;
    private Long empresaId;
    private Long perfilPuestoId;

    public SolicitudReclutamientoRequest() {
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
}