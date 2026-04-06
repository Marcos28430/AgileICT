package com.agileict.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/*
 * Entidad que representa la información técnica y profesional
 * asociada a un ProfesionalTIC.
 *
 * Aquí se recoge la parte más específica del perfil:
 * estudios, especialidad, tecnologías, disponibilidad, etc.
 */
@Entity
public class PerfilProfesional {

    /*
     * Identificador interno técnico del perfil profesional.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPerfilProfesional;

    /*
     * Titulación o estudios realizados.
     */
    @Column(nullable = false)
    private String titulacion;

    /*
     * Especialidad o área principal.
     */
    @Column(nullable = false)
    private String especialidad;

    /*
     * Tecnologías principales que domina el profesional.
     */
    @Column(nullable = false)
    private String tecnologias;

    /*
     * Situación actual del profesional respecto a disponibilidad.
     */
    @Column(nullable = false)
    private String disponibilidad;

    /*
     * Preferencias laborales declaradas.
     */
    @Column(nullable = false)
    private String preferencias;

    /*
     * Indica si el perfil es visible o no dentro del flujo del sistema.
     */
    @Column(nullable = false)
    private Boolean visible;

    public PerfilProfesional() {
    }

    public Long getIdPerfilProfesional() {
        return idPerfilProfesional;
    }

    public void setIdPerfilProfesional(Long idPerfilProfesional) {
        this.idPerfilProfesional = idPerfilProfesional;
    }

    public String getTitulacion() {
        return titulacion;
    }

    public void setTitulacion(String titulacion) {
        this.titulacion = titulacion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTecnologias() {
        return tecnologias;
    }

    public void setTecnologias(String tecnologias) {
        this.tecnologias = tecnologias;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(String preferencias) {
        this.preferencias = preferencias;
    }

    public Boolean getVisible() {
        return visible;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }
}