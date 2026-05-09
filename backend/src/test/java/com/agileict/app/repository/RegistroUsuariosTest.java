package com.agileict.app.repository;

import com.agileict.app.model.Empresa;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase; // <-- IMPORTANTE
import org.springframework.test.context.TestPropertySource;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
// Le decimos a Spring Boot que NO reemplace nuestra configuración
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) 
@TestPropertySource(properties = {
    "spring.sql.init.mode=never", // Ignora el archivo data.sql
    "spring.jpa.hibernate.ddl-auto=create-drop", // Obliga a crear las tablas para el test
    "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS agileict", // Crea el esquema
    "spring.datasource.driverClassName=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password="
})
public class RegistroUsuariosTest {

    @Autowired
    private EmpresaRepository empresaRepository;

    @Test
    public void testRegistroEmpresa_TC3_1() {
        // 1. Preparar datos de la Empresa Cliente
        Empresa nuevaEmpresa = new Empresa();
        nuevaEmpresa.setNombre("TechStart S.L.");
        nuevaEmpresa.setCif("B12345678");
        nuevaEmpresa.setEmail("hr@techstart.com");
        nuevaEmpresa.setPasswordHash("Agile2026!");

        // 2. Guardar en Base de Datos en memoria H2
        Empresa empresaGuardada = empresaRepository.save(nuevaEmpresa);

        // 3. Verificaciones de calidad
        assertNotNull(empresaGuardada.getIdEmpresa(), "El ID no debería ser nulo tras guardarse en BD");
        assertEquals("TechStart S.L.", empresaGuardada.getNombre());
        assertEquals("B12345678", empresaGuardada.getCif());
    }
}