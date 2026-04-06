package com.agileict.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EditarPerfilUIDto {

    @NotBlank
    @Size(max = 255)
    private String nombreUi;

    @Size(max = 4000)
    private String experienciaLaboral;

    @Size(max = 4000)
    private String detalleAcademico;

    @Size(max = 2000)
    private String descripcionUi;

    private String fotoUiActual;

    public String getNombreUi() {
        return nombreUi;
    }

    public void setNombreUi(String nombreUi) {
        this.nombreUi = nombreUi;
    }

    public String getExperienciaLaboral() {
        return experienciaLaboral;
    }

    public void setExperienciaLaboral(String experienciaLaboral) {
        this.experienciaLaboral = experienciaLaboral;
    }

    public String getDetalleAcademico() {
        return detalleAcademico;
    }

    public void setDetalleAcademico(String detalleAcademico) {
        this.detalleAcademico = detalleAcademico;
    }

    public String getDescripcionUi() {
        return descripcionUi;
    }

    public void setDescripcionUi(String descripcionUi) {
        this.descripcionUi = descripcionUi;
    }

    public String getFotoUiActual() {
        return fotoUiActual;
    }

    public void setFotoUiActual(String fotoUiActual) {
        this.fotoUiActual = fotoUiActual;
    }
}
