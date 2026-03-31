# AgileICT Backend

Backend base del MVP implementado con Spring Boot.

## Arquitectura
El proyecto está organizado por capas:
- controller
- service
- repository
- model
- dto

## Entidades implementadas
- Empresa
- ProfesionalTIC
- PerfilProfesional
- PerfilPuesto
- SolicitudReclutamiento
- Suscripcion
- CandidaturaPropuesta

## Base de datos
Actualmente el backend usa H2 persistente en fichero para facilitar el desarrollo local:
- URL: `jdbc:h2:file:./db/agileictdb`

La configuración de PostgreSQL queda prevista para una fase posterior.

## Endpoints base implementados
- `/api/empresas`
- `/api/profesionales`
- `/api/perfiles-profesionales`
- `/api/perfiles-puesto`
- `/api/solicitudes`
- `/api/suscripciones`
- `/api/candidaturas`

## Observaciones
En algunos flujos se usan DTOs para desacoplar la entrada HTTP del modelo interno de entidades.