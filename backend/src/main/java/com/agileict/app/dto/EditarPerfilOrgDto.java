package com.agileict.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EditarPerfilOrgDto {

    @NotBlank
    @Size(max = 4000)
    private String perfilesBuscadosOrg;

    @Size(max = 2000)
    private String descripcionOrg;

    private String logoOrgActual;

    public String getPerfilesBuscadosOrg() {
        return perfilesBuscadosOrg;
    }

    public void setPerfilesBuscadosOrg(String perfilesBuscadosOrg) {
        this.perfilesBuscadosOrg = perfilesBuscadosOrg;
    }

    public String getDescripcionOrg() {
        return descripcionOrg;
    }

    public void setDescripcionOrg(String descripcionOrg) {
        this.descripcionOrg = descripcionOrg;
    }

    public String getLogoOrgActual() {
        return logoOrgActual;
    }

    public void setLogoOrgActual(String logoOrgActual) {
        this.logoOrgActual = logoOrgActual;
    }
}
