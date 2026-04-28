package com.agileict.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/*
 * Marca el interes de un profesional UI por una empresa ORG.
 */
@Entity
public class InteresEmpresaUi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInteres;

    @Column(nullable = false)
    private String fechaInteres;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    @ManyToOne
    @JoinColumn(name = "profesional_id", nullable = false)
    private ProfesionalTIC profesionalTIC;

    public InteresEmpresaUi() {
    }

    public Long getIdInteres() {
        return idInteres;
    }

    public void setIdInteres(Long idInteres) {
        this.idInteres = idInteres;
    }

    public String getFechaInteres() {
        return fechaInteres;
    }

    public void setFechaInteres(String fechaInteres) {
        this.fechaInteres = fechaInteres;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public ProfesionalTIC getProfesionalTIC() {
        return profesionalTIC;
    }

    public void setProfesionalTIC(ProfesionalTIC profesionalTIC) {
        this.profesionalTIC = profesionalTIC;
    }
}
