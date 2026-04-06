package com.agileict.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario_app", schema = "agileict")
public class UsuarioApp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", nullable = false)
    private UserType userType;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profesional_id")
    private ProfesionalTIC profesional;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    @Column(name = "nombre_ui")
    private String nombreUi;

    @Column(name = "foto_ui_path")
    private String fotoUiPath;

    @Column(name = "experiencia_laboral", length = 4000)
    private String experienciaLaboral;

    @Column(name = "detalle_academico", length = 4000)
    private String detalleAcademico;

    @Column(name = "descripcion_ui", length = 2000)
    private String descripcionUi;

    @Column(name = "perfiles_buscados_org", length = 4000)
    private String perfilesBuscadosOrg;

    @Column(name = "logo_org_path")
    private String logoOrgPath;

    @Column(name = "descripcion_org", length = 2000)
    private String descripcionOrg;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ProfesionalTIC getProfesional() {
        return profesional;
    }

    public void setProfesional(ProfesionalTIC profesional) {
        this.profesional = profesional;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public String getNombreUi() {
        return nombreUi;
    }

    public void setNombreUi(String nombreUi) {
        this.nombreUi = nombreUi;
    }

    public String getFotoUiPath() {
        return fotoUiPath;
    }

    public void setFotoUiPath(String fotoUiPath) {
        this.fotoUiPath = fotoUiPath;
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

    public String getPerfilesBuscadosOrg() {
        return perfilesBuscadosOrg;
    }

    public void setPerfilesBuscadosOrg(String perfilesBuscadosOrg) {
        this.perfilesBuscadosOrg = perfilesBuscadosOrg;
    }

    public String getLogoOrgPath() {
        return logoOrgPath;
    }

    public void setLogoOrgPath(String logoOrgPath) {
        this.logoOrgPath = logoOrgPath;
    }

    public String getDescripcionOrg() {
        return descripcionOrg;
    }

    public void setDescripcionOrg(String descripcionOrg) {
        this.descripcionOrg = descripcionOrg;
    }
}
