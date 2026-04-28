package com.agileict.app.model;

import jakarta.persistence.*;

/*
 * Entidad que representa una solicitud de reclutamiento realizada por una empresa
 * para cubrir un perfil de puesto concreto.
 *
 * Esta clase es clave en el flujo principal del MVP.
 */
@Entity
public class SolicitudReclutamiento {

    /*
     * Identificador interno técnico de la solicitud.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSolicitud;

    /*
     * Fecha de creación de la solicitud.
     * De momento se almacena como texto simple para avanzar rápido en el MVP.
     */
    @Column(nullable = false)
    private String fechaSolicitud;

    /*
     * Estado de la solicitud: ABIERTA, EN_PROCESO, CERRADA, etc.
     */
    @Column(nullable = false)
    private String estado;

    /*
     * Observaciones adicionales proporcionadas por la empresa.
     */
    @Column(nullable = true)
    private String observaciones;

    /*
     * Empresa que realiza la solicitud.
     * Relación muchos a uno: una empresa puede tener varias solicitudes.
     */
    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    /*
     * Perfil de puesto que se quiere cubrir.
     * Relación muchos a uno: un perfil de puesto puede aparecer en varias solicitudes.
     */
    @ManyToOne
    @JoinColumn(name = "perfil_puesto_id", nullable = false)
    private PerfilPuesto perfilPuesto;

    /*
     * Profesional destinatario de la solicitud.
     */
    @ManyToOne
    @JoinColumn(name = "profesional_destino_id", nullable = false)
    private ProfesionalTIC profesionalDestino;

    /*
     * Fecha en la que la solicitud se finaliza.
     */
    @Column(nullable = true)
    private String fechaFinalizacion;

    public SolicitudReclutamiento() {
    }

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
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

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public PerfilPuesto getPerfilPuesto() {
        return perfilPuesto;
    }

    public void setPerfilPuesto(PerfilPuesto perfilPuesto) {
        this.perfilPuesto = perfilPuesto;
    }

    public ProfesionalTIC getProfesionalDestino() {
        return profesionalDestino;
    }

    public void setProfesionalDestino(ProfesionalTIC profesionalDestino) {
        this.profesionalDestino = profesionalDestino;
    }

    public String getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(String fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }
}