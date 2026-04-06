package com.agileict.app.model;

import jakarta.persistence.*;

/*
 * Entidad que representa una suscripción contratada por una empresa.
 *
 * Una empresa puede tener varias suscripciones a lo largo del tiempo,
 * por ejemplo de distintos planes o renovaciones.
 */
@Entity
public class Suscripcion {

    /*
     * Identificador interno técnico de la suscripción.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSuscripcion;

    /*
     * Nombre del plan contratado.
     */
    @Column(nullable = false)
    private String plan;

    /*
     * Fecha de inicio de la suscripción.
     * De momento se guarda como texto para simplificar el MVP.
     */
    @Column(nullable = false)
    private String fechaInicio;

    /*
     * Fecha de fin de la suscripción.
     */
    @Column(nullable = false)
    private String fechaFin;

    /*
     * Estado actual de la suscripción.
     * Ejemplo: ACTIVA, CANCELADA, EXPIRADA.
     */
    @Column(nullable = false)
    private String estado;

    /*
     * Empresa a la que pertenece la suscripción.
     * Relación muchos a uno: una empresa puede tener varias suscripciones.
     */
    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    public Suscripcion() {
    }

    public Long getIdSuscripcion() {
        return idSuscripcion;
    }

    public void setIdSuscripcion(Long idSuscripcion) {
        this.idSuscripcion = idSuscripcion;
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

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
}