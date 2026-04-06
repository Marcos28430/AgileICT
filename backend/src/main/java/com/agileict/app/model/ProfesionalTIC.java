package com.agileict.app.model;

import jakarta.persistence.*;

/*
 * Entidad del dominio que representa a un profesional TIC registrado
 * en la plataforma AgileICT.
 *
 * Este usuario podrá mantener un perfil profesional asociado
 * con su especialidad, tecnologías, disponibilidad y preferencias.
 */
@Entity
public class ProfesionalTIC {

    /*
     * Identificador interno técnico del profesional.
     * Se genera automáticamente en la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProfesional;

    /*
     * Nombre completo del profesional.
     */
    @Column(nullable = false)
    private String nombre;

    /*
     * NIF o documento identificativo.
     * Debe ser único en el sistema.
     */
    @Column(nullable = false, unique = true)
    private String nif;

    /*
     * Correo electrónico de acceso.
     * Debe ser único.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /*
     * Contraseña almacenada en forma de hash.
     */
    @Column(nullable = false)
    private String passwordHash;

    @Column
    private String telefono;

    @Column
    private String modalidad;

    /*
     * Relación 1:1 con PerfilProfesional.
     *
     * Cada profesional tiene asociado un único perfil profesional.
     * Cascade.ALL permite que, si en el futuro guardamos el profesional
     * junto con su perfil, ambos puedan persistirse conjuntamente.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "perfil_profesional_id")
    private PerfilProfesional perfilProfesional;

    /*
     * Constructor vacío obligatorio para JPA.
     */
    public ProfesionalTIC() {
    }

    public Long getIdProfesional() {
        return idProfesional;
    }

    public void setIdProfesional(Long idProfesional) {
        this.idProfesional = idProfesional;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public PerfilProfesional getPerfilProfesional() {
        return perfilProfesional;
    }

    public void setPerfilProfesional(PerfilProfesional perfilProfesional) {
        this.perfilProfesional = perfilProfesional;
    }
}