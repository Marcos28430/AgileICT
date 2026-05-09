package com.agileict.app.repository;

import com.agileict.app.model.ProfesionalTIC; 
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.TestPropertySource;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) 
@TestPropertySource(properties = {
    "spring.sql.init.mode=never",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS agileict",
    "spring.datasource.driverClassName=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password="
})
public class RegistroProfesionalTest {

    @Autowired
    private ProfesionalTICRepository profesionalRepository;

    @Test
    public void testRegistroProfesional_TC3_2() {
        // 1. Preparar datos del Profesional TIC Plan de Pruebas
        ProfesionalTIC nuevoProfesional = new ProfesionalTIC();
        nuevoProfesional.setNombre("Lucía García Martín");
        nuevoProfesional.setNif("87654321X");
        nuevoProfesional.setEmail("lucia.garcia@alumnos.upm.es");
        nuevoProfesional.setPasswordHash("JuniorDev2026");

        // 2. Guardar en Base de Datos en memoria H2
        ProfesionalTIC profesionalGuardado = profesionalRepository.save(nuevoProfesional);

        // 3. Verificaciones de calidad
        assertNotNull(profesionalGuardado.getIdProfesional(), "El ID no debería ser nulo");
        assertEquals("Lucía García Martín", profesionalGuardado.getNombre());
    }
}