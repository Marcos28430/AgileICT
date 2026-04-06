package com.agileict.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/*
 * Entidad que representa el perfil de puesto que una empresa desea cubrir.
 *
 * Esta clase recoge la información básica del puesto:
 * título, descripción, especialidad, tecnologías requeridas, modalidad,
 * tipo de incorporación y experiencia mínima.
 */
@Entity
public class PerfilPuesto {

    /*
     * Identificador interno técnico del perfil de puesto.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPerfilPuesto;

    /*
     * Nombre o denominación del puesto.
     */
    @Column(nullable = false)
    private String titulo;

    /*
     * Descripción general del puesto.
     */
    @Column(nullable = false)
    private String descripcion;

    /*
     * Área técnica principal del puesto.
     */
    @Column(nullable = false)
    private String especialidad;

    /*
     * Tecnologías clave requeridas.
     */
    @Column(nullable = false)
    private String tecnologiasClave;

    /*
     * Modalidad del puesto: presencial, híbrido o remoto.
     */
    @Column(nullable = false)
    private String modalidad;

    /*
     * Tipo de incorporación o colaboración.
     */
    @Column(nullable = false)
    private String tipoIncorporacion;

    /*
     * Nivel mínimo de experiencia esperado.
     */
    @Column(nullable = false)
    private String experienciaMinima;

    public PerfilPuesto() {
    }

    public Long getIdPerfilPuesto() {
        return idPerfilPuesto;
    }

    public void setIdPerfilPuesto(Long idPerfilPuesto) {
        this.idPerfilPuesto = idPerfilPuesto;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTecnologiasClave() {
        return tecnologiasClave;
    }

    public void setTecnologiasClave(String tecnologiasClave) {
        this.tecnologiasClave = tecnologiasClave;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getTipoIncorporacion() {
        return tipoIncorporacion;
    }

    public void setTipoIncorporacion(String tipoIncorporacion) {
        this.tipoIncorporacion = tipoIncorporacion;
    }

    public String getExperienciaMinima() {
        return experienciaMinima;
    }

    public void setExperienciaMinima(String experienciaMinima) {
        this.experienciaMinima = experienciaMinima;
    }
}