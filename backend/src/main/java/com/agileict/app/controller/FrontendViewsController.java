package com.agileict.app.controller;

import com.agileict.app.dto.RegistroOrgDto;
import com.agileict.app.dto.RegistroUIDto;
import com.agileict.app.service.UsuarioAppService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class FrontendViewsController {

        @Value("${use_server:false}")
        private boolean useServer;

        private final UsuarioAppService usuarioAppService;

        public FrontendViewsController(UsuarioAppService usuarioAppService) {
                this.usuarioAppService = usuarioAppService;
        }

    @GetMapping("/inicio")
    public String inicio() {
        return "pages/inicio";
    }

        @GetMapping("/login")
        public String login(@RequestParam(defaultValue = "ui") String tipo, Model model) {
                String tipoNormalizado = "org".equalsIgnoreCase(tipo) ? "org" : "ui";
                model.addAttribute("tipo", tipoNormalizado);
        return "pages/login";
    }

    @GetMapping("/registro")
        public String registro(
                        @RequestParam(defaultValue = "ui") String tipo,
                        @RequestParam(required = false) String modalidad,
                        Model model) {
                String tipoNormalizado = "org".equalsIgnoreCase(tipo) ? "org" : "ui";
                model.addAttribute("tipo", tipoNormalizado);
                model.addAttribute("modalidadSeleccionada", modalidad);

                if ("org".equals(tipoNormalizado)) {
                        if (!model.containsAttribute("registroOrgDto")) {
                                model.addAttribute("registroOrgDto", new RegistroOrgDto());
                        }
                        model.addAttribute("perfilInteresOptions", List.of(
                                        "Backend Java",
                                        "Frontend",
                                        "Data Engineering",
                                        "Cloud",
                                        "QA Automation",
                                        "DevOps"
                        ));
                        return "pages/registro-org";
                }

        if (!model.containsAttribute("registroUIDto")) {
                model.addAttribute("registroUIDto", new RegistroUIDto());
        }

        model.addAttribute("especialidadOptions", List.of(
                "Backend Java",
                "Frontend",
                "Data Engineering",
                "Cloud"
        ));
        model.addAttribute("modalidadOptions", List.of(
                "Hibrido",
                "Remoto",
                "Presencial"
        ));
        model.addAttribute("disponibilidadOptions", List.of(
                "Inmediata",
                "15 dias",
                "30 dias"
        ));
        return "pages/registro";
    }

        @GetMapping("/registro-org")
        public String registroOrg(@RequestParam(required = false) String modalidad, Model model) {
                model.addAttribute("tipo", "org");
                model.addAttribute("modalidadSeleccionada", modalidad);
                if (!model.containsAttribute("registroOrgDto")) {
                        model.addAttribute("registroOrgDto", new RegistroOrgDto());
                }
                model.addAttribute("perfilInteresOptions", List.of(
                                "Backend Java",
                                "Frontend",
                                "Data Engineering",
                                "Cloud",
                                "QA Automation",
                                "DevOps"
                ));
                return "pages/registro-org";
        }

        @GetMapping("/dashboard")
        public String dashboard(
                        @RequestParam(defaultValue = "org") String tipo,
                        @RequestParam(required = false) String modalidad,
                        Model model) {
                String tipoNormalizado = "org".equalsIgnoreCase(tipo) ? "org" : "ui";
                model.addAttribute("tipo", tipoNormalizado);
                model.addAttribute("modalidadSeleccionada", modalidad);

                if ("ui".equals(tipoNormalizado)) {
                        model.addAttribute("usingServerData", useServer);
                        if (useServer) {
                                model.addAttribute("empresasCompatibles", getUiCompatibleCompaniesFromServer());
                                model.addAttribute("ofertasDirectas", getUiDirectOffersFromServer());
                        } else {
                                model.addAttribute("empresasCompatibles", getUiCompatibleCompaniesMock());
                                model.addAttribute("ofertasDirectas", getUiDirectOffersMock());
                        }
                        model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                        return "pages/dashboard-ui";
                }

                model.addAttribute("usingServerData", useServer);
                if (useServer) {
                        model.addAttribute("orgSpecialtyColumns", getOrgSpecialtyColumnsFromServer());
                } else {
                        model.addAttribute("orgSpecialtyColumns", getOrgSpecialtyColumnsMock());
                }
                model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                return "pages/dashboard";
    }

        @GetMapping("/dashboard-ui")
        public String dashboardUi(@RequestParam(required = false) String modalidad, Model model) {
                model.addAttribute("tipo", "ui");
                model.addAttribute("modalidadSeleccionada", modalidad);
                model.addAttribute("usingServerData", useServer);

                if (useServer) {
                        model.addAttribute("empresasCompatibles", getUiCompatibleCompaniesFromServer());
                        model.addAttribute("ofertasDirectas", getUiDirectOffersFromServer());
                } else {
                        model.addAttribute("empresasCompatibles", getUiCompatibleCompaniesMock());
                        model.addAttribute("ofertasDirectas", getUiDirectOffersMock());
                }

                model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                return "pages/dashboard-ui";
        }

    @GetMapping("/view5")
    public String view5(Model model) {
        model.addAttribute("dashboardSections", getDashboardSections());
        return "pages/view5";
    }

    @GetMapping("/view6")
    public String view6(Model model) {
        model.addAttribute("groupedBlocks", getGroupedBlocks());
        return "pages/view6";
    }

    @GetMapping("/view7")
    public String view7(Model model) {
        model.addAttribute("groupedBlocks", getGroupedBlocks());
        return "pages/view7";
    }

    @GetMapping("/formulario")
    public String formulario(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        // Si no está autenticado, redirige a login
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        // Verificar si es usuario UI
        boolean isUI = authentication.getAuthorities().stream()
                .map(auth -> auth.getAuthority())
                .anyMatch("ROLE_UI"::equals);
        
        // Si es usuario UI, redirige a su dashboard
        if (isUI) {
            return "redirect:/dashboard-ui";
        }
        
        // Solo ORG pueden ver el formulario avanzado
        model.addAttribute("sectorOptions", List.of(
                "Fintech",
                "Healthtech",
                "Retail",
                "Industria"
        ));
        model.addAttribute("rangoOptions", List.of(
                "30K - 40K",
                "40K - 55K",
                "55K - 70K",
                "70K+"
        ));
        model.addAttribute("duracionOptions", List.of(
                "1 mes",
                "2 meses",
                "3 meses",
                "6 meses"
        ));
        model.addAttribute("idiomaOptions", List.of(
                "Espanol",
                "Ingles B2",
                "Ingles C1"
        ));
        return "pages/formulario";
    }

    // --- NUEVO: MÉTODO POST PARA PROCESAR EL FORMULARIO ---
    @PostMapping("/formulario")
    public String procesarFormulario(RedirectAttributes redirectAttributes) {
        // Aquí en el futuro recogerás los datos del form y los guardarás en la base de datos
        
        // Creamos la "llave" temporal que le da permiso para ver la confirmación
        redirectAttributes.addFlashAttribute("formularioCompletado", true);
        
        // Redirigimos a la vista 9 (que es tu confirmación)
        return "redirect:/confirmar"; 
    }

    @GetMapping("/confirmar")
    public String confirmar(Model model) {
        // COMPROBACIÓN DE SEGURIDAD: 
        // Si no trae la llave del formulario, lo mandamos de vuelta
        if (!model.containsAttribute("formularioCompletado")) {
            return "redirect:/formulario";
        }

        // Si trae la llave, cargamos los datos normalmente
        model.addAttribute("resumenItems", List.of(
                new SummaryData("Posicion", "Product Designer"),
                new SummaryData("Empresa", "Nova Systems"),
                new SummaryData("Modalidad", "Hibrido"),
                new SummaryData("Estado", "Pendiente de envio")
        ));
        return "pages/confirmar";
    }

    // --- NUEVO: MÉTODO POST PARA FINALIZAR EL ENVÍO Y VOLVER AL DASHBOARD ---
    @PostMapping("/finalizar-formulario")
    public String finalizarFormulario() {
        // Aquí es donde en el futuro guardarás la oferta final validada en BBDD
        System.out.println("Solicitud final enviada, redirigiendo al dashboard...");
        
        // Redirigir al dashboard para cerrar el flujo de trabajo limpiamente
        return "redirect:/dashboard"; 
    }

    private List<SectionData> getDashboardSections() {
        return List.of(
                new SectionData("Talento recomendado", List.of(
                        new ItemData("T-101", "Backend Java", "Experiencia solida en Spring Boot, APIs REST y SQL."),
                        new ItemData("T-102", "Frontend React", "Perfil orientado a interfaces SaaS y experiencia de usuario."),
                        new ItemData("T-103", "QA Automation", "Automatizacion de pruebas E2E y pipelines de CI/CD.")
                )),
                new SectionData("Demandas activas", List.of(
                        new ItemData("D-201", "Tech Lead", "Coordinacion tecnica de equipo y arquitectura cloud."),
                        new ItemData("D-202", "Data Analyst", "Analitica de negocio y construccion de dashboards."),
                        new ItemData("D-203", "DevOps Engineer", "Gestion de infraestructura y despliegues continuos.")
                )),
                new SectionData("Perfiles en proceso", List.of(
                        new ItemData("P-301", "Scrum Master", "Facilitacion agile, seguimiento de sprint y coaching."),
                        new ItemData("P-302", "Mobile Engineer", "Desarrollo multiplataforma con enfoque mobile-first."),
                        new ItemData("P-303", "UI Specialist", "Diseno visual consistente con enfoque en conversion.")
                )),
                new SectionData("Canales de captacion", List.of(
                        new ItemData("C-401", "Networking", "Activacion de red de talento y referidos."),
                        new ItemData("C-402", "Comunidad tech", "Publicacion de vacantes en comunidades especializadas."),
                        new ItemData("C-403", "Partners", "Colaboracion con academias y consultoras aliadas.")
                ))
        );
    }

    private List<GroupData> getGroupedBlocks() {
        return List.of(
                new GroupData("Competencias clave", List.of(
                        new ItemData("K-11", "Spring Boot", "Framework principal para construir servicios robustos."),
                        new ItemData("K-12", "TypeScript", "Tipado estatico para frontend mantenible."),
                        new ItemData("K-13", "SQL", "Consultas optimizadas y modelado relacional.")
                )),
                new GroupData("Prioridades de negocio", List.of(
                        new ItemData("B-21", "Time to Hire", "Reducir el tiempo de cobertura de vacantes criticas."),
                        new ItemData("B-22", "Calidad tecnica", "Elevar el ajuste tecnico y cultural de perfiles."),
                        new ItemData("B-23", "Escalabilidad", "Sostener crecimiento sin perder velocidad operativa.")
                ))
        );
    }

        private List<OrgSpecialtyColumnData> getOrgSpecialtyColumnsFromServer() {
                // TODO: Reemplazar por lectura real desde BBDD cuando se implemente la capa de dominio.
                return List.of();
        }

        private List<OrgSpecialtyColumnData> getOrgSpecialtyColumnsMock() {
                return List.of(
                                new OrgSpecialtyColumnData("Backend Java", "3 vacantes", List.of(
                                                new OrgCandidateData("BJ-01", "Adrian Molina", "Spring Boot, JPA y APIs REST", "Inmediata", "96%"),
                                                new OrgCandidateData("BJ-02", "Laura Nieto", "Arquitectura hexagonal y testing", "15 dias", "92%"),
                                                new OrgCandidateData("BJ-03", "Marco Sierra", "Integraciones y SQL de alto rendimiento", "30 dias", "89%")
                                )),
                                new OrgSpecialtyColumnData("Frontend", "4 vacantes", List.of(
                                                new OrgCandidateData("FE-11", "Claudia Rios", "React, TypeScript y diseno de componentes", "Inmediata", "95%"),
                                                new OrgCandidateData("FE-12", "Sergio Pardo", "Next.js, accesibilidad y performance", "15 dias", "90%"),
                                                new OrgCandidateData("FE-13", "Elena Flores", "UI systems y UX writing", "Inmediata", "88%"),
                                                new OrgCandidateData("FE-14", "Pablo Conde", "State management y testing E2E", "30 dias", "86%")
                                )),
                                new OrgSpecialtyColumnData("Data Engineering", "2 vacantes", List.of(
                                                new OrgCandidateData("DE-21", "Natalia Vega", "Pipelines con Spark y dbt", "15 dias", "94%"),
                                                new OrgCandidateData("DE-22", "Bruno Cano", "Data Lake y modelado analitico", "Inmediata", "91%"),
                                                new OrgCandidateData("DE-23", "Irene Castro", "Airflow, Python y calidad de datos", "30 dias", "87%")
                                )),
                                new OrgSpecialtyColumnData("Cloud", "3 vacantes", List.of(
                                                new OrgCandidateData("CL-31", "Raul Oliva", "AWS, Terraform y seguridad", "Inmediata", "93%"),
                                                new OrgCandidateData("CL-32", "Paula Crespo", "Kubernetes y observabilidad", "15 dias", "90%"),
                                                new OrgCandidateData("CL-33", "Daniel Ramos", "Cost optimization y finops", "30 dias", "86%")
                                )),
                                new OrgSpecialtyColumnData("QA Automation", "2 vacantes", List.of(
                                                new OrgCandidateData("QA-41", "Marta Segura", "Playwright, Cypress y pipelines", "Inmediata", "95%"),
                                                new OrgCandidateData("QA-42", "Diego Arce", "Testing API y estrategia de calidad", "15 dias", "91%"),
                                                new OrgCandidateData("QA-43", "Julia Prado", "Regression suites y reporte de riesgo", "30 dias", "85%")
                                )),
                                new OrgSpecialtyColumnData("DevOps", "2 vacantes", List.of(
                                                new OrgCandidateData("DO-51", "Ivan Rey", "CI/CD con GitHub Actions y ArgoCD", "Inmediata", "94%"),
                                                new OrgCandidateData("DO-52", "Nora Salas", "SRE, alerting y respuesta a incidentes", "15 dias", "90%"),
                                                new OrgCandidateData("DO-53", "Alberto Vera", "Automatizacion de despliegues en multi cloud", "30 dias", "87%")
                                ))
                );
        }

        private List<CompanyCardData> getUiCompatibleCompaniesFromServer() {
                // TODO: Reemplazar por lectura real desde BBDD cuando se implemente la capa de dominio.
                return List.of();
        }

        private List<CompanyCardData> getUiDirectOffersFromServer() {
                // TODO: Reemplazar por lectura real desde BBDD cuando se implemente la capa de dominio.
                return List.of();
        }

        private List<CompanyCardData> getUiCompatibleCompaniesMock() {
                return List.of(
                                new CompanyCardData("C-01", "Nova Systems", "NS", "https://ui-avatars.com/api/?name=Nova+Systems&background=0f172a&color=ffffff&size=128", "Buscamos perfiles con ganas de aprender en proyectos de producto digital."),
                                new CompanyCardData("C-02", "Blue Orbit", "BO", "https://ui-avatars.com/api/?name=Blue+Orbit&background=0369a1&color=ffffff&size=128", "Te ofrecemos mentoria, plan de carrera y un equipo colaborativo desde el dia uno."),
                                new CompanyCardData("C-03", "Pixel Forge", "PF", "https://ui-avatars.com/api/?name=Pixel+Forge&background=7c3aed&color=ffffff&size=128", "Queremos talento para crecer en frontend moderno y buenas practicas de desarrollo.")
                );
        }

        private List<CompanyCardData> getUiDirectOffersMock() {
                return List.of(
                                new CompanyCardData("O-11", "CloudMint", "CM", "https://ui-avatars.com/api/?name=CloudMint&background=16a34a&color=ffffff&size=128", "Te hemos preseleccionado para una posicion con onboarding estructurado y soporte continuo."),
                                new CompanyCardData("O-12", "Data Harbor", "DH", "https://ui-avatars.com/api/?name=Data+Harbor&background=ea580c&color=ffffff&size=128", "Oferta directa con acompanamiento tecnico, certificaciones y crecimiento por objetivos."),
                                new CompanyCardData("O-13", "Tech Avenue", "TA", "https://ui-avatars.com/api/?name=Tech+Avenue&background=1d4ed8&color=ffffff&size=128", "Nos interesa tu perfil para una vacante con revision semanal y roadmap de aprendizaje.")
                );
        }

    public record SectionData(String title, List<ItemData> items) {
    }

    public record GroupData(String title, List<ItemData> items) {
    }

    public record ItemData(String id, String name, String description) {
    }

                public record OrgSpecialtyColumnData(String specialty, String openPositions, List<OrgCandidateData> profiles) {
                }

                public record OrgCandidateData(String id, String fullName, String summary, String availability, String matchScore) {
                }

        public record CompanyCardData(String id, String name, String initials, String logoUrl, String message) {
        }

    public record SummaryData(String label, String value) {
    }

        private String obtenerEmailUsuarioLogado() {
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

                if (authentication == null) {
                        return "";
                }

                String email = authentication.getName();
                if (email == null || "anonymousUser".equalsIgnoreCase(email)) {
                        return "";
                }

                try {
                        return usuarioAppService.loadUserByUsername(email).getUsername();
                } catch (Exception ex) {
                        return email;
                }
        }
}
