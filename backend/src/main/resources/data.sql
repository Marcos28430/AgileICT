-- LIMPIAR
TRUNCATE TABLE agileict.candidatura_propuesta RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.solicitud_reclutamiento RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.suscripcion RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.profesionaltic RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.perfil_puesto RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.perfil_profesional RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.empresa RESTART IDENTITY CASCADE;
TRUNCATE TABLE agileict.usuario_app RESTART IDENTITY CASCADE;

--INSERT EMPRESA

INSERT INTO agileict.empresa (cif, email, nombre, password_hash)
VALUES
('A12345678', 'rrhh@telefonica.com', 'Telefónica', 'Password123'),
('B12345678', 'rrhh@indra.com', 'Indra', 'Password123'),
('C12345678', 'rrhh@accenture.com', 'Accenture', 'Password123'),
('D12345678', 'rrhh@nttdata.com', 'NTT DATA', 'Password123'),
('E12345678', 'rrhh@deloitte.com', 'Deloitte', 'Password123'),
('F12345678', 'rrhh@everis.com', 'Everis', 'Password123'),
('G12345678', 'rrhh@vodafone.com', 'Vodafone', 'Password123'),
('H12345678', 'rrhh@orange.com', 'Orange', 'Password123'),
('I12345678', 'rrhh@bbva.com', 'BBVA Tech', 'Password123'),
('J12345678', 'rrhh@santander.com', 'Santander Tecnología', 'Password123'),
('K12345678', 'rrhh@ibm.com', 'IBM', 'Password123'),
('L12345678', 'rrhh@oracle.com', 'Oracle', 'Password123'),
('M12345678', 'rrhh@amazon.com', 'Amazon Web Services', 'Password123'),
('N12345678', 'rrhh@google.com', 'Google Cloud', 'Password123'),
('O12345678', 'rrhh@microsoft.com', 'Microsoft', 'Password123');

--INSERT PROFESIONAL

INSERT INTO agileict.perfil_profesional
(disponibilidad, especialidad, preferencias, tecnologias, titulacion, visible)
VALUES
('Inmediata', 'Ciberseguridad', 'Remoto', 'Wireshark, Kali Linux, SIEM, Splunk', 'Ingeniería Informática', true),

('15 días', 'Backend', 'Híbrido', 'Java, Spring Boot, Hibernate, SQL', 'Ingeniería Telecomunicaciones', true),

('1 mes', 'Cloud', 'Remoto', 'AWS, Docker, Kubernetes, Terraform', 'Ingeniería Informática', true),

('Inmediata', 'Data Engineer', 'Híbrido', 'Python, Spark, Hadoop, SQL', 'Máster Big Data', true),

('15 días', 'DevOps', 'Remoto', 'Jenkins, Docker, Kubernetes, GitHub Actions', 'Ingeniería Software', true),

('Inmediata', 'Frontend', 'Presencial', 'React, Angular, JavaScript, TypeScript', 'Ingeniería Multimedia', true),

('1 mes', 'Full Stack', 'Híbrido', 'Java, Spring, React, PostgreSQL', 'Ingeniería Informática', true),

('Inmediata', 'Redes', 'Presencial', 'Cisco, VLAN, OSPF, BGP', 'Ingeniería Telecomunicaciones', true),

('15 días', 'IA / Machine Learning', 'Remoto', 'Python, TensorFlow, PyTorch', 'Máster IA', true),

('1 mes', 'Pentester', 'Remoto', 'Burp Suite, Metasploit, Nmap', 'Ciberseguridad', true),

('Inmediata', 'Administrador de Sistemas', 'Presencial', 'Linux, Bash, Ansible', 'ASIR', true),

('15 días', 'Analista SOC', 'Híbrido', 'QRadar, Splunk, ELK', 'Ciberseguridad', true),

('1 mes', 'QA Engineer', 'Remoto', 'Selenium, Cypress, JUnit', 'Ingeniería Software', true),

('Inmediata', 'Mobile Developer', 'Híbrido', 'Kotlin, Swift, Flutter', 'Ingeniería Informática', true),

('15 días', 'Blockchain Developer', 'Remoto', 'Solidity, Ethereum, Web3', 'Ingeniería Informática', true);


--INSERT PUESTO

INSERT INTO agileict.perfil_puesto
(descripcion, especialidad, experiencia_minima, modalidad, tecnologias_clave, tipo_incorporacion, titulo)
VALUES
('Gestión de incidentes y monitorización de seguridad', 'Ciberseguridad', '2 años', 'Remoto', 'Splunk, SIEM, Wireshark', 'Inmediata', 'Analista SOC'),

('Desarrollo de APIs y microservicios', 'Backend', '1 año', 'Híbrido', 'Java, Spring Boot, PostgreSQL', 'Inmediata', 'Junior Java Developer'),

('Administración de infraestructura cloud', 'Cloud', '2 años', 'Remoto', 'AWS, Terraform, Docker', '15 días', 'Cloud Engineer'),

('Diseño y mantenimiento de pipelines de datos', 'Data Engineer', '2 años', 'Híbrido', 'Python, Spark, SQL', 'Inmediata', 'Data Engineer'),

('Automatización CI/CD y despliegues', 'DevOps', '2 años', 'Remoto', 'Jenkins, Kubernetes, Docker', '15 días', 'DevOps Engineer'),

('Desarrollo de interfaces web modernas', 'Frontend', '1 año', 'Presencial', 'React, TypeScript, CSS', 'Inmediata', 'Frontend Developer'),

('Desarrollo full stack de aplicaciones', 'Full Stack', '2 años', 'Híbrido', 'Java, React, SQL', '1 mes', 'Full Stack Developer'),

('Configuración y mantenimiento de redes', 'Redes', '2 años', 'Presencial', 'Cisco, OSPF, VLAN', 'Inmediata', 'Ingeniero de Redes'),

('Desarrollo de modelos predictivos', 'Machine Learning', '2 años', 'Remoto', 'Python, TensorFlow, Scikit', '1 mes', 'ML Engineer'),

('Pruebas de intrusión y auditorías', 'Pentesting', '2 años', 'Remoto', 'Burp Suite, Nmap, Kali', 'Inmediata', 'Pentester'),

('Administración de servidores Linux', 'Sistemas', '1 año', 'Presencial', 'Linux, Bash, Ansible', '15 días', 'Administrador de Sistemas'),

('Análisis de alertas de seguridad', 'Ciberseguridad', '1 año', 'Híbrido', 'QRadar, ELK, SIEM', 'Inmediata', 'Analista de Seguridad'),

('Automatización de pruebas software', 'QA', '1 año', 'Remoto', 'Selenium, Cypress, JUnit', '15 días', 'QA Engineer'),

('Desarrollo de aplicaciones móviles', 'Mobile', '2 años', 'Híbrido', 'Kotlin, Swift, Flutter', '1 mes', 'Mobile Developer'),

('Desarrollo smart contracts', 'Blockchain', '2 años', 'Remoto', 'Solidity, Ethereum, Web3', 'Inmediata', 'Blockchain Developer');


--INSERT PROFESIONAL TIC

INSERT INTO agileict.profesionaltic
(email, modalidad, nif, nombre, password_hash, telefono, perfil_profesional_id)
VALUES
('pedro@gmail.com', 'Híbrido', '12345678A', 'Pedro de la Horra', 'Profesional123', '600111111', 1),
('juan@gmail.com', 'Remoto', '12345678B', 'Juan García', 'Profesional123', '600222222', 2),
('laura@gmail.com', 'Presencial', '12345678C', 'Laura Sánchez', 'Profesional123', '600333333', 3),
('marta@gmail.com', 'Remoto', '12345678D', 'Marta López', 'Profesional123', '600444444', 4),
('carlos@gmail.com', 'Híbrido', '12345678E', 'Carlos Ruiz', 'Profesional123', '600555555', 5),
('ana@gmail.com', 'Remoto', '12345678F', 'Ana Martín', 'Profesional123', '600666666', 6),
('david@gmail.com', 'Presencial', '12345678G', 'David Torres', 'Profesional123', '600777777', 7),
('lucia@gmail.com', 'Híbrido', '12345678H', 'Lucía Fernández', 'Profesional123', '600888888', 8),
('sergio@gmail.com', 'Remoto', '12345678I', 'Sergio Romero', 'Profesional123', '600999999', 9),
('elena@gmail.com', 'Presencial', '12345678J', 'Elena Gil', 'Profesional123', '600101010', 10);


--INSERT USUARIO APP

INSERT INTO agileict.usuario_app
(created_at, descripcion_org, descripcion_ui, detalle_academico, email, experiencia_laboral, foto_ui_path, logo_org_path, nombre_ui, password, perfiles_buscados_org, user_type, empresa_id, profesional_id)
VALUES

-- EMPRESAS
(NOW(), 'Empresa líder en telecomunicaciones', NULL, NULL, 'rrhh@telefonica.com', NULL, NULL, '/logos/telefonica.png', 'Telefonica RRHH', 'Password123', 'Backend, Cloud, Redes', 'ORG', 1, NULL),

(NOW(), 'Consultoría tecnológica internacional', NULL, NULL, 'rrhh@indra.com', NULL, NULL, '/logos/indra.png', 'Indra Jobs', 'Password123', 'QA, DevOps, Java', 'ORG', 2, NULL),

(NOW(), 'Transformación digital y consultoría', NULL, NULL, 'talent@accenture.com', NULL, NULL, '/logos/accenture.png', 'Accenture Talent', 'Password123', 'Frontend, FullStack', 'ORG', 3, NULL),

(NOW(), 'Servicios cloud e IT', NULL, NULL, 'hr@nttdata.com', NULL, NULL, '/logos/nttdata.png', 'NTT Data Careers', 'Password123', 'Cloud, Data, ML', 'ORG', 4, NULL),

(NOW(), 'Consultoría estratégica global', NULL, NULL, 'rrhh@deloitte.com', NULL, NULL, '/logos/deloitte.png', 'Deloitte Careers', 'Password123', 'QA, Cloud, Ciberseguridad', 'ORG', 5, NULL),

(NOW(), 'Operador internacional de telecomunicaciones', NULL, NULL, 'rrhh@vodafone.com', NULL, NULL, '/logos/vodafone.png', 'Vodafone Jobs', 'Password123', 'Redes, Backend, DevOps', 'ORG', 7, NULL),

-- PROFESIONALES
(NOW(), NULL, 'Ingeniero Telecom especializado en redes', 'Grado en Ingeniería Telecom', 'pedro@gmail.com', '5 meses prácticas y proyectos', '/img/pedro.png', NULL, 'Pedro', 'Profesional123', NULL, 'UI', NULL, 1),

(NOW(), NULL, 'Desarrollador Backend Java', 'Ingeniería Informática', 'juan@gmail.com', '2 años en backend', '/img/juan.png', NULL, 'Juan', 'Profesional123', NULL, 'UI', NULL, 2),

(NOW(), NULL, 'Analista SOC y ciberseguridad', 'Máster en Ciberseguridad', 'laura@gmail.com', '1 año SOC', '/img/laura.png', NULL, 'Laura', 'Profesional123', NULL, 'UI', NULL, 3),

(NOW(), NULL, 'Frontend React Developer', 'Bootcamp Full Stack', 'marta@gmail.com', '2 años frontend', '/img/marta.png', NULL, 'Marta', 'Profesional123', NULL, 'UI', NULL, 4),

(NOW(), NULL, 'Cloud Engineer AWS', 'Ingeniería Software', 'carlos@gmail.com', '3 años cloud', '/img/carlos.png', NULL, 'Carlos', 'Profesional123', NULL, 'UI', NULL, 5),

(NOW(), NULL, 'Data Engineer Python', 'Ingeniería de Datos', 'ana@gmail.com', '2 años ETL', '/img/ana.png', NULL, 'Ana', 'Profesional123', NULL, 'UI', NULL, 6),

(NOW(), NULL, 'DevOps Engineer', 'Ingeniería Informática', 'david@gmail.com', '3 años en automatización CI/CD', '/img/david.png', NULL, 'David', 'Profesional123', NULL, 'UI', NULL, 7),

(NOW(), NULL, 'Ingeniera de Redes', 'Ingeniería Telecomunicaciones', 'lucia@gmail.com', '2 años en redes Cisco', '/img/lucia.png', NULL, 'Lucía', 'Profesional123', NULL, 'UI', NULL, 8);


--INSERT SOLICITUD RECLUTAMIENTO

INSERT INTO agileict.solicitud_reclutamiento
(estado, fecha_solicitud, observaciones, empresa_id, perfil_puesto_id)
VALUES
('Abierta', '2026-04-23', 'Buscamos incorporación inmediata', 1, 1),
('Abierta', '2026-04-23', 'Proyecto internacional', 2, 2),
('En proceso', '2026-04-22', 'Experiencia en cloud requerida', 3, 3),
('Abierta', '2026-04-21', 'Trabajo remoto disponible', 4, 4),
('Cerrada', '2026-04-20', 'Vacante cubierta', 5, 5),
('Abierta', '2026-04-19', 'Equipo joven y dinámico', 6, 6),
('En proceso', '2026-04-18', 'Urgente contratación', 7, 7),
('Abierta', '2026-04-17', 'Proyecto de ciberseguridad', 8, 8),
('Abierta', '2026-04-16', 'Experiencia mínima 2 años', 9, 9),
('Cerrada', '2026-04-15', 'Proceso finalizado', 10, 10);


--INSERT SUSCRIPCION

INSERT INTO agileict.suscripcion
(estado, fecha_fin, fecha_inicio, plan, empresa_id)
VALUES
('Activa', '2027-04-23', '2026-04-23', 'Premium', 1),
('Activa', '2027-04-23', '2026-04-23', 'Premium', 2),
('Activa', '2027-04-23', '2026-04-23', 'Enterprise', 3),
('Activa', '2027-04-23', '2026-04-23', 'Básico', 4),
('Cancelada', '2026-12-31', '2026-01-01', 'Básico', 5),
('Activa', '2027-04-23', '2026-04-23', 'Premium', 6),
('Pendiente', '2027-04-23', '2026-04-23', 'Enterprise', 7),
('Activa', '2027-04-23', '2026-04-23', 'Premium', 8),
('Activa', '2027-04-23', '2026-04-23', 'Básico', 9),
('Cancelada', '2026-10-01', '2026-02-01', 'Básico', 10);


--INSERT CANDIDATURA PROPUESTA

INSERT INTO agileict.candidatura_propuesta
(comentarios, estado, fecha_candidatura, profesional_id, solicitud_id)
VALUES
('Interesado en la vacante', 'Pendiente', '2026-04-23', 1, 1),
('Experiencia ajustada al puesto', 'En revisión', '2026-04-23', 2, 2),
('Perfil muy adecuado', 'Aceptada', '2026-04-22', 3, 3),
('Candidato con buen portfolio', 'Pendiente', '2026-04-21', 4, 4),
('No cumple requisitos', 'Rechazada', '2026-04-20', 5, 5),
('Experiencia sólida', 'Aceptada', '2026-04-19', 6, 6),
('Buen encaje cultural', 'En revisión', '2026-04-18', 7, 7),
('Pendiente de entrevista', 'Pendiente', '2026-04-17', 8, 8),
('Perfil técnico excelente', 'Aceptada', '2026-04-16', 9, 9),
('En espera de validación', 'En revisión', '2026-04-15', 10, 10);