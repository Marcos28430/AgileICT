package com.agileict.app.repository;

import com.agileict.app.model.UsuarioApp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioAppRepository extends JpaRepository<UsuarioApp, Long> {
    Optional<UsuarioApp> findByEmail(String email);
}
