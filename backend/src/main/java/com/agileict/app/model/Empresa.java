package com.agileict.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/*
 * Entidad del dominio que representa una empresa cliente de AgileICT.
 *
 * Esta clase se mapeará a una tabla de la base de datos mediante JPA/Hibernate.
 * Cada empresa podrá suscribirse al servicio y crear solicitudes de reclutamiento.
 */
@Entity
public class Empresa {

    /*
     * Identificador interno técnico de la empresa.
     * Se genera automáticamente en la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmpresa;

    /*
     * Nombre de la empresa.
     * Es obligatorio.
     */
    @Column(nullable = false)
    private String nombre;

    /*
     * CIF de la empresa.
     * Debe ser único en el sistema.
     */
    @Column(nullable = false, unique = true)
    private String cif;

    /*
     * Email de acceso o contacto principal.
     * También debe ser único.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /*
     * Contraseña almacenada como hash.
     * No debe guardarse nunca en texto plano.
     */
    @Column(nullable = false)
    private String passwordHash;

    /*
     * Constructor vacío obligatorio para JPA.
     */
    public Empresa() {
    }

    public Long getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(Long idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}