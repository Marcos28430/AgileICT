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
('A12345678', 'rrhh@telefonica.com', 'Telefónica', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('B12345678', 'rrhh@indra.com', 'Indra', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('C12345678', 'rrhh@accenture.com', 'Accenture', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('D12345678', 'rrhh@nttdata.com', 'NTT DATA', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('E12345678', 'rrhh@deloitte.com', 'Deloitte', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('F12345678', 'rrhh@everis.com', 'Everis', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('G12345678', 'rrhh@vodafone.com', 'Vodafone', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('H12345678', 'rrhh@orange.com', 'Orange', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('I12345678', 'rrhh@bbva.com', 'BBVA Tech', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('J12345678', 'rrhh@santander.com', 'Santander Tecnología', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('K12345678', 'rrhh@ibm.com', 'IBM', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('L12345678', 'rrhh@oracle.com', 'Oracle', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('M12345678', 'rrhh@amazon.com', 'Amazon Web Services', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('N12345678', 'rrhh@google.com', 'Google Cloud', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('O12345678', 'rrhh@microsoft.com', 'Microsoft', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa'),
('Z12345678', 'admin.org@agileict.com', 'AgileICT Admin', '$2a$10$EPLZQ.nxmS4YdvH0oYfHpehFFqQKa8uFke63fRMkOlr.ZLElCuRSW');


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

INSERT INTO agileict.perfil_profesional
(disponibilidad, especialidad, preferencias, tecnologias, titulacion, visible)
VALUES
('Inmediata', 'Backend', 'Hibrido', 'Java, Spring Boot, Kafka, PostgreSQL', 'Ingenieria Informatica', true),
('15 dias', 'Frontend', 'Remoto', 'React, TypeScript, Tailwind, UX', 'Ingenieria Multimedia', true),
('1 mes', 'Data Engineering', 'Hibrido', 'Python, Spark, dbt, Airflow', 'Master Big Data', true),
('Inmediata', 'Cloud', 'Remoto', 'AWS, Terraform, Kubernetes, Helm', 'Ingenieria Informatica', true),
('15 dias', 'DevOps', 'Presencial', 'Docker, GitHub Actions, Prometheus', 'Ingenieria Software', true),
('1 mes', 'QA', 'Remoto', 'Cypress, Playwright, JUnit, Postman', 'Ingenieria Software', true),
('Inmediata', 'Mobile', 'Hibrido', 'Kotlin, Swift, Flutter, Firebase', 'Ingenieria Informatica', true),
('15 dias', 'Ciberseguridad', 'Remoto', 'SIEM, Splunk, WAF, OWASP', 'Ciberseguridad', true),
('1 mes', 'Full Stack', 'Hibrido', 'Java, React, SQL, Docker', 'Ingenieria Informatica', true),
('Inmediata', 'IA / Machine Learning', 'Remoto', 'Python, TensorFlow, PyTorch, NLP', 'Master IA', true),
('Inmediata', 'Backend', 'Hibrido', 'Java, Spring Boot, APIs, SQL', 'Ingenieria Informatica', true);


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
('pedro@gmail.com', 'Híbrido', '12345678A', 'Pedro de la Horra', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600111111', 1),
('juan@gmail.com', 'Remoto', '12345678B', 'Juan García', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600222222', 2),
('laura@gmail.com', 'Presencial', '12345678C', 'Laura Sánchez', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600333333', 3),
('marta@gmail.com', 'Remoto', '12345678D', 'Marta López', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600444444', 4),
('carlos@gmail.com', 'Híbrido', '12345678E', 'Carlos Ruiz', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600555555', 5),
('ana@gmail.com', 'Remoto', '12345678F', 'Ana Martín', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600666666', 6),
('david@gmail.com', 'Presencial', '12345678G', 'David Torres', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600777777', 7),
('lucia@gmail.com', 'Híbrido', '12345678H', 'Lucía Fernández', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600888888', 8),
('sergio@gmail.com', 'Remoto', '12345678I', 'Sergio Romero', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600999999', 9),
('elena@gmail.com', 'Presencial', '12345678J', 'Elena Gil', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600101010', 10);

INSERT INTO agileict.profesionaltic
(email, modalidad, nif, nombre, password_hash, telefono, perfil_profesional_id)
VALUES
('carmen@gmail.com', 'Hibrido', '12345678K', 'Carmen Prieto', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600111112', 11),
('miguel@gmail.com', 'Remoto', '12345678L', 'Miguel Santos', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600222223', 12),
('sofia@gmail.com', 'Hibrido', '12345678M', 'Sofia Ruiz', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600333334', 13),
('raul@gmail.com', 'Remoto', '12345678N', 'Raul Ortega', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600444445', 14),
('ines@gmail.com', 'Presencial', '12345678O', 'Ines Molina', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600555556', 15),
('dani@gmail.com', 'Remoto', '12345678P', 'Dani Castro', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600666667', 16),
('nuria@gmail.com', 'Hibrido', '12345678Q', 'Nuria Vega', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600777778', 17),
('alvaro@gmail.com', 'Remoto', '12345678R', 'Alvaro Diaz', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600888889', 18),
('lucas@gmail.com', 'Hibrido', '12345678S', 'Lucas Perez', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600999990', 19),
('marina@gmail.com', 'Remoto', '12345678T', 'Marina Cruz', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', '600101011', 20),
('admin.ui@agileict.com', 'Hibrido', '12345678U', 'Admin', '$2a$10$EPLZQ.nxmS4YdvH0oYfHpehFFqQKa8uFke63fRMkOlr.ZLElCuRSW', '600101012', 26);

--INSERT USUARIO_APP

INSERT INTO agileict.usuario_app
(created_at, descripcion_org, descripcion_ui, detalle_academico, email, experiencia_laboral, foto_ui_path, logo_org_path, nombre_ui, password, perfiles_buscados_org, user_type, empresa_id, profesional_id)
VALUES

-- EMPRESAS
(NOW(), 'Empresa líder en telecomunicaciones', NULL, NULL, 'rrhh@telefonica.com', NULL, NULL, '/logos/telefonica.png', 'Telefonica RRHH', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'Backend, Cloud, Redes', 'ORG', 1, NULL),
(NOW(), 'Consultoría tecnológica internacional', NULL, NULL, 'rrhh@indra.com', NULL, NULL, '/logos/indra.png', 'Indra Jobs', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'QA, DevOps, Java', 'ORG', 2, NULL),
(NOW(), 'Transformación digital y consultoría', NULL, NULL, 'talent@accenture.com', NULL, NULL, '/logos/accenture.png', 'Accenture Talent', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'Frontend, FullStack', 'ORG', 3, NULL),
(NOW(), 'Servicios cloud e IT', NULL, NULL, 'hr@nttdata.com', NULL, NULL, '/logos/nttdata.png', 'NTT Data Careers', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'Cloud, Data, ML', 'ORG', 4, NULL),
(NOW(), 'Consultoría estratégica global', NULL, NULL, 'rrhh@deloitte.com', NULL, NULL, '/logos/deloitte.png', 'Deloitte Careers', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'QA, Cloud, Ciberseguridad', 'ORG', 5, NULL),
(NOW(), 'Operador internacional de telecomunicaciones', NULL, NULL, 'rrhh@vodafone.com', NULL, NULL, '/logos/vodafone.png', 'Vodafone Jobs', '$2a$12$pmduvpzddHbxQY.OS7nMqe4VFdEONttsnfPU5O16OxG7pq6TrJkqa', 'Redes, Backend, DevOps', 'ORG', 7, NULL),
(NOW(), 'Cuenta administrativa ORG', NULL, NULL, 'admin.org@agileict.com', NULL, NULL, '/logos/agileict.png', 'AgileICT Admin', '$2a$10$EPLZQ.nxmS4YdvH0oYfHpehFFqQKa8uFke63fRMkOlr.ZLElCuRSW', 'Backend, Cloud, Redes', 'ORG', 16, NULL),

-- PROFESIONALES
(NOW(), NULL, 'Ingeniero Telecom especializado en redes', 'Grado en Ingeniería Telecom', 'pedro@gmail.com', '5 meses prácticas y proyectos', '/img/pedro.png', NULL, 'Pedro', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 1),
(NOW(), NULL, 'Desarrollador Backend Java', 'Ingeniería Informática', 'juan@gmail.com', '2 años en backend', '/img/juan.png', NULL, 'Juan', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 2),
(NOW(), NULL, 'Analista SOC y ciberseguridad', 'Máster en Ciberseguridad', 'laura@gmail.com', '1 año SOC', '/img/laura.png', NULL, 'Laura', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 3),
(NOW(), NULL, 'Frontend React Developer', 'Bootcamp Full Stack', 'marta@gmail.com', '2 años frontend', '/img/marta.png', NULL, 'Marta', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 4),
(NOW(), NULL, 'Cloud Engineer AWS', 'Ingeniería Software', 'carlos@gmail.com', '3 años cloud', '/img/carlos.png', NULL, 'Carlos', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 5),
(NOW(), NULL, 'Data Engineer Python', 'Ingeniería de Datos', 'ana@gmail.com', '2 años ETL', '/img/ana.png', NULL, 'Ana', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 6),
(NOW(), NULL, 'DevOps Engineer', 'Ingeniería Informática', 'david@gmail.com', '3 años en automatización CI/CD', '/img/david.png', NULL, 'David', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 7),
(NOW(), NULL, 'Ingeniera de Redes', 'Ingeniería Telecomunicaciones', 'lucia@gmail.com', '2 años en redes Cisco', '/img/lucia.png', NULL, 'Lucía', '$2a$12$WZCeeqML.EVd.ghLnFGkaOc5lmvp0Ui0fS9jjCibGLYmyWBk69/e6', NULL, 'UI', NULL, 8),
(NOW(), NULL, 'Cuenta administrativa UI', 'Ingenieria Informatica', 'admin.ui@agileict.com', 'Administrador de plataforma', '/img/admin.png', NULL, 'Admin', '$2a$10$EPLZQ.nxmS4YdvH0oYfHpehFFqQKa8uFke63fRMkOlr.ZLElCuRSW', NULL, 'UI', NULL, 21);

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