package com.agileict.app.controller;

import com.agileict.app.dto.RegistroOrgDto;
import com.agileict.app.dto.RegistroUIDto;
import com.agileict.app.model.Empresa;
import com.agileict.app.model.InteresEmpresaUi;
import com.agileict.app.model.PerfilProfesional;
import com.agileict.app.model.PerfilPuesto;
import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.model.SolicitudReclutamiento;
import com.agileict.app.model.UserType;
import com.agileict.app.model.UsuarioApp;
import com.agileict.app.repository.EmpresaRepository;
import com.agileict.app.repository.InteresEmpresaUiRepository;
import com.agileict.app.repository.PerfilPuestoRepository;
import com.agileict.app.repository.ProfesionalTICRepository;
import com.agileict.app.repository.SolicitudReclutamientoRepository;
import com.agileict.app.repository.UsuarioAppRepository;
import com.agileict.app.service.UsuarioAppService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
public class FrontendViewsController {

        @Value("${use_server:false}")
        private boolean useServer;

        private final UsuarioAppService usuarioAppService;
        private final UsuarioAppRepository usuarioAppRepository;
        private final EmpresaRepository empresaRepository;
        private final InteresEmpresaUiRepository interesEmpresaUiRepository;
        private final SolicitudReclutamientoRepository solicitudReclutamientoRepository;
        private final PerfilPuestoRepository perfilPuestoRepository;
        private final ProfesionalTICRepository profesionalTICRepository;

        public FrontendViewsController(UsuarioAppService usuarioAppService,
                                       UsuarioAppRepository usuarioAppRepository,
                                       EmpresaRepository empresaRepository,
                                       InteresEmpresaUiRepository interesEmpresaUiRepository,
                                       SolicitudReclutamientoRepository solicitudReclutamientoRepository,
                                       PerfilPuestoRepository perfilPuestoRepository,
                                       ProfesionalTICRepository profesionalTICRepository) {
                this.usuarioAppService = usuarioAppService;
                this.usuarioAppRepository = usuarioAppRepository;
                this.empresaRepository = empresaRepository;
                this.interesEmpresaUiRepository = interesEmpresaUiRepository;
                this.solicitudReclutamientoRepository = solicitudReclutamientoRepository;
                this.perfilPuestoRepository = perfilPuestoRepository;
                this.profesionalTICRepository = profesionalTICRepository;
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
                populateOrgFormOptions(model);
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

        @GetMapping("/solicitudes-aceptadas")
        public String solicitudesAceptadas(Model model) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                        return "redirect:/dashboard";
                }

                Long empresaId = usuario.getEmpresa().getIdEmpresa();
                List<SolicitudReclutamiento> solicitudes = solicitudReclutamientoRepository
                        .findByEmpresa_IdEmpresaAndEstadoIgnoreCase(empresaId, "Aceptada");

                List<OrgAcceptedSolicitudData> aceptadas = solicitudes.stream()
                        .map(this::toAcceptedData)
                        .toList();

                model.addAttribute("solicitudesAceptadas", aceptadas);
                model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                return "pages/solicitudes-aceptadas";
        }

        @GetMapping("/solicitudes-finalizadas")
        public String solicitudesFinalizadas(Model model) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                        return "redirect:/dashboard";
                }

                Long empresaId = usuario.getEmpresa().getIdEmpresa();
                List<SolicitudReclutamiento> solicitudes = solicitudReclutamientoRepository
                        .findByEmpresa_IdEmpresaAndEstadoIgnoreCase(empresaId, "Finalizada");

                List<OrgFinalizedSolicitudData> finalizadas = solicitudes.stream()
                        .map(this::toFinalizedData)
                        .toList();

                model.addAttribute("solicitudesFinalizadas", finalizadas);
                model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                return "pages/solicitudes-finalizadas";
        }

        @PostMapping("/solicitudes-aceptadas/{idSolicitud}/finalizar")
        public String finalizarSolicitud(@PathVariable Long idSolicitud,
                                         RedirectAttributes redirectAttributes) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                        return "redirect:/dashboard";
                }

                SolicitudReclutamiento solicitud = solicitudReclutamientoRepository.findById(idSolicitud).orElse(null);
                if (solicitud == null || solicitud.getEmpresa() == null) {
                        redirectAttributes.addFlashAttribute("finalizarError", "La solicitud ya no esta disponible.");
                        return "redirect:/solicitudes-aceptadas";
                }

                Long empresaId = usuario.getEmpresa().getIdEmpresa();
                if (!empresaId.equals(solicitud.getEmpresa().getIdEmpresa())) {
                        redirectAttributes.addFlashAttribute("finalizarError", "No puedes finalizar esta solicitud.");
                        return "redirect:/solicitudes-aceptadas";
                }

                if (!"aceptada".equalsIgnoreCase(solicitud.getEstado())) {
                        redirectAttributes.addFlashAttribute("finalizarError", "La solicitud no esta en estado aceptada.");
                        return "redirect:/solicitudes-aceptadas";
                }

                solicitud.setEstado("Finalizada");
                solicitud.setFechaFinalizacion(LocalDate.now().toString());
                solicitudReclutamientoRepository.save(solicitud);

                redirectAttributes.addFlashAttribute("finalizarOk", "Solicitud finalizada correctamente.");
                return "redirect:/solicitudes-aceptadas";
        }

        @PostMapping("/dashboard-ui/ofertas/{idSolicitud}/aceptar")
        public String aceptarOferta(@PathVariable Long idSolicitud,
                                    RedirectAttributes redirectAttributes) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.UI || usuario.getProfesional() == null) {
                        return "redirect:/dashboard-ui";
                }

                SolicitudReclutamiento solicitud = solicitudReclutamientoRepository.findById(idSolicitud).orElse(null);
                if (solicitud == null || solicitud.getProfesionalDestino() == null) {
                        redirectAttributes.addFlashAttribute("acceptOfferError", "La oferta ya no esta disponible.");
                        return "redirect:/dashboard-ui";
                }

                Long profesionalId = usuario.getProfesional().getIdProfesional();
                Long profesionalDestinoId = solicitud.getProfesionalDestino().getIdProfesional();

                if (!profesionalId.equals(profesionalDestinoId)) {
                        redirectAttributes.addFlashAttribute("acceptOfferError", "No puedes aceptar una oferta de otro profesional.");
                        return "redirect:/dashboard-ui";
                }

                if (!"enviada".equalsIgnoreCase(solicitud.getEstado())) {
                        redirectAttributes.addFlashAttribute("acceptOfferError", "Esta oferta ya no esta pendiente.");
                        return "redirect:/dashboard-ui";
                }

                solicitud.setEstado("Aceptada");
                solicitudReclutamientoRepository.save(solicitud);

                redirectAttributes.addFlashAttribute("acceptOfferSuccess", "Oferta aceptada correctamente.");
                return "redirect:/dashboard-ui";
        }

        @PostMapping("/dashboard-ui/empresas/{idEmpresa}/interes")
        public String registrarInteresEmpresa(@PathVariable Long idEmpresa,
                                              RedirectAttributes redirectAttributes) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.UI || usuario.getProfesional() == null) {
                        return "redirect:/dashboard-ui";
                }

                Empresa empresa = empresaRepository.findById(idEmpresa).orElse(null);
                if (empresa == null) {
                        redirectAttributes.addFlashAttribute("interesError", "Empresa no encontrada.");
                        return "redirect:/dashboard-ui";
                }

                Long profesionalId = usuario.getProfesional().getIdProfesional();
                if (profesionalId == null) {
                        redirectAttributes.addFlashAttribute("interesError", "Profesional no valido.");
                        return "redirect:/dashboard-ui";
                }

                boolean existe = interesEmpresaUiRepository
                        .findByEmpresa_IdEmpresaAndProfesionalTIC_IdProfesional(idEmpresa, profesionalId)
                        .isPresent();
                if (!existe) {
                        InteresEmpresaUi interes = new InteresEmpresaUi();
                        interes.setEmpresa(empresa);
                        interes.setProfesionalTIC(usuario.getProfesional());
                        interes.setFechaInteres(LocalDate.now().toString());
                        interesEmpresaUiRepository.save(interes);
                }

                redirectAttributes.addFlashAttribute("interesOk", "Interes registrado.");
                return "redirect:/dashboard-ui";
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

                populateOrgCandidateSearchOptions(model);
                model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
        return "pages/formulario";
    }

                @PostMapping("/formulario/buscar")
                public String buscarCandidatos(@RequestParam String posicion,
                                               @RequestParam String especialidad,
                                               @RequestParam String tecnologiasClave,
                                               @RequestParam(required = false) String disponibilidad,
                                               @RequestParam(required = false) String descripcion,
                                               @RequestParam(required = false) String filtroRemoto,
                                               RedirectAttributes redirectAttributes) {
                        UsuarioApp usuario = getUsuarioAutenticado();
                        if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                                return "redirect:/dashboard";
                        }

                        String cleanEspecialidad = sanitizeText(especialidad, "");
                        String cleanTecnologias = sanitizeText(tecnologiasClave, "");
                        if (cleanEspecialidad.isEmpty() || cleanTecnologias.isEmpty()) {
                                redirectAttributes.addFlashAttribute("busquedaError", "Indica especialidad y tecnologias clave para buscar candidatos.");
                                return "redirect:/formulario";
                        }

                        PerfilPuesto perfilPuesto = new PerfilPuesto();
                        perfilPuesto.setTitulo(sanitizeText(posicion, "Puesto"));
                        perfilPuesto.setDescripcion(sanitizeText(descripcion, ""));
                        perfilPuesto.setEspecialidad(cleanEspecialidad);
                        perfilPuesto.setTecnologiasClave(cleanTecnologias);
                        perfilPuesto.setModalidad(filtroRemoto != null ? "Remoto" : "Hibrido");
                        perfilPuesto.setTipoIncorporacion(sanitizeText(disponibilidad, ""));
                        perfilPuesto.setExperienciaMinima("N/A");

                        PerfilPuesto saved = perfilPuestoRepository.save(perfilPuesto);
                        redirectAttributes.addFlashAttribute("busquedaOk", "Perfil guardado. Mostrando candidatos afines.");
                        return "redirect:/formulario/resultados?perfilPuestoId=" + saved.getIdPerfilPuesto();
                }

                @GetMapping("/formulario/resultados")
                public String formularioResultados(@RequestParam Long perfilPuestoId,
                                                   Model model,
                                                   RedirectAttributes redirectAttributes) {
                        UsuarioApp usuario = getUsuarioAutenticado();
                        if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                                return "redirect:/dashboard";
                        }

                        PerfilPuesto perfilPuesto = perfilPuestoRepository.findById(perfilPuestoId).orElse(null);
                        if (perfilPuesto == null) {
                                redirectAttributes.addFlashAttribute("busquedaError", "No se encontro el perfil de puesto.");
                                return "redirect:/formulario";
                        }

                        model.addAttribute("perfilPuesto", perfilPuesto);
                        model.addAttribute("candidatos", getOrgCandidateMatches(perfilPuesto));
                        model.addAttribute("emailUsuario", obtenerEmailUsuarioLogado());
                        return "pages/formulario-resultados";
                }

                @PostMapping("/formulario/enviar")
                public String enviarSolicitudDesdeBusqueda(@RequestParam Long perfilPuestoId,
                                                           @RequestParam Long profesionalId,
                                                           RedirectAttributes redirectAttributes) {
                        UsuarioApp usuario = getUsuarioAutenticado();
                        if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                                return "redirect:/dashboard";
                        }

                        PerfilPuesto perfilPuesto = perfilPuestoRepository.findById(perfilPuestoId).orElse(null);
                        if (perfilPuesto == null) {
                                redirectAttributes.addFlashAttribute("enviarError", "El perfil de puesto ya no esta disponible.");
                                return "redirect:/formulario";
                        }

                        ProfesionalTIC profesionalDestino = profesionalTICRepository.findById(profesionalId).orElse(null);
                        if (profesionalDestino == null) {
                                redirectAttributes.addFlashAttribute("enviarError", "El profesional ya no esta disponible.");
                                return "redirect:/formulario/resultados?perfilPuestoId=" + perfilPuestoId;
                        }

                        Empresa empresaOrigen = usuario.getEmpresa();
                        SolicitudReclutamiento solicitud = new SolicitudReclutamiento();
                        solicitud.setEmpresa(empresaOrigen);
                        solicitud.setPerfilPuesto(perfilPuesto);
                        solicitud.setProfesionalDestino(profesionalDestino);
                        solicitud.setFechaSolicitud(LocalDate.now().toString());
                        solicitud.setEstado("Enviada");
                        int affinity = calculateAffinityScore(perfilPuesto, profesionalDestino);
                        solicitud.setObservaciones("Solicitud enviada desde busqueda | Afinidad: " + affinity + "%");
                        solicitudReclutamientoRepository.save(solicitud);

                        redirectAttributes.addFlashAttribute("enviarOk", "Solicitud enviada a " + sanitizeText(profesionalDestino.getNombre(), "UI") + ".");
                        return "redirect:/formulario/resultados?perfilPuestoId=" + perfilPuestoId;
                }

    // --- NUEVO: MÉTODO POST PARA PROCESAR EL FORMULARIO ---
        @PostMapping("/formulario")
        public String procesarFormulario(@RequestParam String posicion,
                                                                         @RequestParam String empresa,
                                                                         @RequestParam String sector,
                                                                         @RequestParam String rangoSalarial,
                                                                         @RequestParam String duracion,
                                                                         @RequestParam String idioma,
                                                                         @RequestParam(required = false) String descripcion,
                                                                         @RequestParam(required = false) String filtroTecnico,
                                                                         @RequestParam(required = false) String filtroRemoto,
                                                                         @RequestParam Long profesionalId,
                                                                         RedirectAttributes redirectAttributes) {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                        return "redirect:/dashboard";
                }

                ProfesionalTIC profesionalDestino = profesionalTICRepository.findById(profesionalId).orElse(null);
                if (profesionalDestino == null) {
                        redirectAttributes.addFlashAttribute("formularioError", "Selecciona un profesional valido.");
                        return "redirect:/formulario";
                }

                PerfilPuesto perfilPuesto = new PerfilPuesto();
                perfilPuesto.setTitulo(sanitizeText(posicion, "Puesto"));
                perfilPuesto.setDescripcion(buildDescripcionOferta(descripcion, empresa, sector, rangoSalarial, duracion, idioma));
                perfilPuesto.setEspecialidad(sanitizeText(sector, "General"));
                perfilPuesto.setTecnologiasClave(sanitizeText(idioma, "N/A"));
                perfilPuesto.setModalidad(filtroRemoto != null ? "Remoto" : "Hibrido");
                perfilPuesto.setTipoIncorporacion(sanitizeText(duracion, ""));
                perfilPuesto.setExperienciaMinima(sanitizeText(rangoSalarial, ""));
                PerfilPuesto perfilPuestoPersistido = perfilPuestoRepository.save(perfilPuesto);

                Empresa empresaOrigen = usuario.getEmpresa();
                SolicitudReclutamiento solicitud = new SolicitudReclutamiento();
                solicitud.setEmpresa(empresaOrigen);
                solicitud.setPerfilPuesto(perfilPuestoPersistido);
                solicitud.setProfesionalDestino(profesionalDestino);
                solicitud.setFechaSolicitud(LocalDate.now().toString());
                solicitud.setEstado("Enviada");
                solicitud.setObservaciones(buildObservacionesSolicitud(empresa, sector, rangoSalarial, duracion, idioma, filtroTecnico, filtroRemoto));
                solicitudReclutamientoRepository.save(solicitud);

                                redirectAttributes.addFlashAttribute("formularioOk", "Solicitud enviada correctamente.");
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
                List<ProfesionalTIC> profesionales = profesionalTICRepository.findAll();
                if (profesionales.isEmpty()) {
                        return List.of();
                }

                Set<Long> interesados = new HashSet<>();
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario != null && usuario.getUserType() == UserType.ORG && usuario.getEmpresa() != null) {
                        Long empresaId = usuario.getEmpresa().getIdEmpresa();
                        interesados = interesEmpresaUiRepository.findByEmpresa_IdEmpresa(empresaId).stream()
                                .map(interes -> interes.getProfesionalTIC() == null ? null : interes.getProfesionalTIC().getIdProfesional())
                                .filter(id -> id != null)
                                .collect(java.util.stream.Collectors.toSet());
                }

                Map<String, List<OrgCandidateData>> grouped = new LinkedHashMap<>();
                for (ProfesionalTIC profesional : profesionales) {
                        if (profesional == null) {
                                continue;
                        }
                        PerfilProfesional perfil = profesional.getPerfilProfesional();
                        if (perfil != null && Boolean.FALSE.equals(perfil.getVisible())) {
                                continue;
                        }

                        String specialty = sanitizeText(perfil == null ? null : perfil.getEspecialidad(), "General");
                        boolean interesado = profesional != null
                                && profesional.getIdProfesional() != null
                                && interesados.contains(profesional.getIdProfesional());
                        OrgCandidateData candidate = toOrgCandidateData(profesional, interesado);
                        if (candidate == null) {
                                continue;
                        }
                        grouped.computeIfAbsent(specialty, key -> new ArrayList<>())
                                .add(candidate);
                }

                if (grouped.isEmpty()) {
                        return List.of();
                }

                return grouped.entrySet().stream()
                        .map(entry -> new OrgSpecialtyColumnData(
                                entry.getKey(),
                                entry.getValue().size() + " perfiles",
                                entry.getValue()))
                        .toList();
        }

        private List<OrgSpecialtyColumnData> getOrgSpecialtyColumnsMock() {
                return List.of(
                                new OrgSpecialtyColumnData("Backend Java", "3 vacantes", List.of(
                                                new OrgCandidateData("BJ-01", "Adrian Molina", "Spring Boot, JPA y APIs REST", "Inmediata", "96%", false),
                                                new OrgCandidateData("BJ-02", "Laura Nieto", "Arquitectura hexagonal y testing", "15 dias", "92%", false),
                                                new OrgCandidateData("BJ-03", "Marco Sierra", "Integraciones y SQL de alto rendimiento", "30 dias", "89%", false)
                                )),
                                new OrgSpecialtyColumnData("Frontend", "4 vacantes", List.of(
                                                new OrgCandidateData("FE-11", "Claudia Rios", "React, TypeScript y diseno de componentes", "Inmediata", "95%", false),
                                                new OrgCandidateData("FE-12", "Sergio Pardo", "Next.js, accesibilidad y performance", "15 dias", "90%", false),
                                                new OrgCandidateData("FE-13", "Elena Flores", "UI systems y UX writing", "Inmediata", "88%", false),
                                                new OrgCandidateData("FE-14", "Pablo Conde", "State management y testing E2E", "30 dias", "86%", false)
                                )),
                                new OrgSpecialtyColumnData("Data Engineering", "2 vacantes", List.of(
                                                new OrgCandidateData("DE-21", "Natalia Vega", "Pipelines con Spark y dbt", "15 dias", "94%", false),
                                                new OrgCandidateData("DE-22", "Bruno Cano", "Data Lake y modelado analitico", "Inmediata", "91%", false),
                                                new OrgCandidateData("DE-23", "Irene Castro", "Airflow, Python y calidad de datos", "30 dias", "87%", false)
                                )),
                                new OrgSpecialtyColumnData("Cloud", "3 vacantes", List.of(
                                                new OrgCandidateData("CL-31", "Raul Oliva", "AWS, Terraform y seguridad", "Inmediata", "93%", false),
                                                new OrgCandidateData("CL-32", "Paula Crespo", "Kubernetes y observabilidad", "15 dias", "90%", false),
                                                new OrgCandidateData("CL-33", "Daniel Ramos", "Cost optimization y finops", "30 dias", "86%", false)
                                )),
                                new OrgSpecialtyColumnData("QA Automation", "2 vacantes", List.of(
                                                new OrgCandidateData("QA-41", "Marta Segura", "Playwright, Cypress y pipelines", "Inmediata", "95%", false),
                                                new OrgCandidateData("QA-42", "Diego Arce", "Testing API y estrategia de calidad", "15 dias", "91%", false),
                                                new OrgCandidateData("QA-43", "Julia Prado", "Regression suites y reporte de riesgo", "30 dias", "85%", false)
                                )),
                                new OrgSpecialtyColumnData("DevOps", "2 vacantes", List.of(
                                                new OrgCandidateData("DO-51", "Ivan Rey", "CI/CD con GitHub Actions y ArgoCD", "Inmediata", "94%", false),
                                                new OrgCandidateData("DO-52", "Nora Salas", "SRE, alerting y respuesta a incidentes", "15 dias", "90%", false),
                                                new OrgCandidateData("DO-53", "Alberto Vera", "Automatizacion de despliegues en multi cloud", "30 dias", "87%", false)
                                ))
                );
        }

        private List<CompanyCardData> getUiCompatibleCompaniesFromServer() {
                List<UsuarioApp> orgUsers = usuarioAppRepository.findAll().stream()
                        .filter(user -> user != null && user.getUserType() == UserType.ORG && user.getEmpresa() != null)
                        .toList();

                if (orgUsers.isEmpty()) {
                        return List.of();
                }

                return orgUsers.stream()
                        .map(this::toCompanyCardData)
                        .toList();
        }

        private List<DirectOfferCardData> getUiDirectOffersFromServer() {
                UsuarioApp usuario = getUsuarioAutenticado();
                if (usuario == null || usuario.getUserType() != UserType.UI || usuario.getProfesional() == null) {
                        return List.of();
                }

                Long profesionalId = usuario.getProfesional().getIdProfesional();
                return solicitudReclutamientoRepository
                        .findByProfesionalDestino_IdProfesionalAndEstadoIgnoreCase(profesionalId, "Enviada")
                        .stream()
                        .map(this::toDirectOfferData)
                        .toList();
        }

        private List<CompanyCardData> getUiCompatibleCompaniesMock() {
                return List.of(
                                new CompanyCardData(1L, "Nova Systems", "Producto digital", "NS", "https://ui-avatars.com/api/?name=Nova+Systems&background=0f172a&color=ffffff&size=128", "Buscamos perfiles con ganas de aprender en proyectos de producto digital."),
                                new CompanyCardData(2L, "Blue Orbit", "Consultoria", "BO", "https://ui-avatars.com/api/?name=Blue+Orbit&background=0369a1&color=ffffff&size=128", "Te ofrecemos mentoria, plan de carrera y un equipo colaborativo desde el dia uno."),
                                new CompanyCardData(3L, "Pixel Forge", "Frontend", "PF", "https://ui-avatars.com/api/?name=Pixel+Forge&background=7c3aed&color=ffffff&size=128", "Queremos talento para crecer en frontend moderno y buenas practicas de desarrollo.")
                );
        }

        private List<DirectOfferCardData> getUiDirectOffersMock() {
                return List.of(
                                new DirectOfferCardData(null, "CloudMint", "CM", "https://ui-avatars.com/api/?name=CloudMint&background=16a34a&color=ffffff&size=128", "Te hemos preseleccionado para una posicion con onboarding estructurado y soporte continuo."),
                                new DirectOfferCardData(null, "Data Harbor", "DH", "https://ui-avatars.com/api/?name=Data+Harbor&background=ea580c&color=ffffff&size=128", "Oferta directa con acompanamiento tecnico, certificaciones y crecimiento por objetivos."),
                                new DirectOfferCardData(null, "Tech Avenue", "TA", "https://ui-avatars.com/api/?name=Tech+Avenue&background=1d4ed8&color=ffffff&size=128", "Nos interesa tu perfil para una vacante con revision semanal y roadmap de aprendizaje.")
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

                                public record OrgCandidateData(String id, String fullName, String summary, String availability, String matchScore, boolean interesado) {
                                }

                public record CompanyCardData(Long empresaId, String name, String sector, String initials, String logoUrl, String message) {
                }

                public record DirectOfferCardData(Long requestId, String name, String initials, String logoUrl, String message) {
                }

                public record UiProfesionalOptionData(Long id, String label) {
                }

                public record OrgCandidateMatchData(Long id,
                                                   String fullName,
                                                   String specialty,
                                                   String technologies,
                                                   String availability,
                                                   String modalidad,
                                                   int affinityScore) {
                }

                public record OrgAcceptedSolicitudData(Long requestId, String fechaSolicitud, String puesto, String profesionalNombre, String profesionalEmail) {
                }

                public record OrgFinalizedSolicitudData(String fechaFinalizacion, String profesionalNombre, String profesionalEmail) {
                }

        public record SummaryData(String label, String value) {
        }

                private List<UiProfesionalOptionData> getProfesionalesUiOptions() {
                        return profesionalTICRepository.findAll().stream()
                                .map(this::toUiOption)
                                .toList();
                }

                private UiProfesionalOptionData toUiOption(ProfesionalTIC profesional) {
                        String nombre = sanitizeText(profesional.getNombre(), "UI");
                        String email = sanitizeText(profesional.getEmail(), "sin correo");
                        return new UiProfesionalOptionData(profesional.getIdProfesional(), nombre + " - " + email);
                }

                private DirectOfferCardData toDirectOfferData(SolicitudReclutamiento solicitud) {
                        Empresa empresa = solicitud.getEmpresa();
                        PerfilPuesto perfil = solicitud.getPerfilPuesto();
                        String name = empresa == null ? "Empresa" : sanitizeText(empresa.getNombre(), "Empresa");
                        String initials = buildInitials(name);
                        String logoUrl = buildAvatarUrl(name);
                        String message = buildDirectOfferMessage(perfil, solicitud.getObservaciones());
                        return new DirectOfferCardData(solicitud.getIdSolicitud(), name, initials, logoUrl, message);
                }

                private CompanyCardData toCompanyCardData(UsuarioApp usuario) {
                        Empresa empresa = usuario.getEmpresa();
                        String name = empresa == null ? "Empresa" : sanitizeText(empresa.getNombre(), "Empresa");
                        String sector = buildCompanySector(usuario);
                        String initials = buildInitials(name);
                        String logoUrl = resolveCompanyLogo(usuario.getLogoOrgPath(), name);
                        String message = buildCompanyMessage(usuario);
                        Long empresaId = empresa == null ? null : empresa.getIdEmpresa();
                        return new CompanyCardData(empresaId, name, sector, initials, logoUrl, message);
                }

                private OrgAcceptedSolicitudData toAcceptedData(SolicitudReclutamiento solicitud) {
                        PerfilPuesto perfil = solicitud.getPerfilPuesto();
                        String puesto = perfil == null ? "Puesto no definido" : sanitizeText(perfil.getTitulo(), "Puesto no definido");
                        ProfesionalTIC profesional = solicitud.getProfesionalDestino();
                        String nombre = profesional == null ? "UI" : sanitizeText(profesional.getNombre(), "UI");
                        String email = profesional == null ? "sin correo" : sanitizeText(profesional.getEmail(), "sin correo");
                        return new OrgAcceptedSolicitudData(solicitud.getIdSolicitud(), solicitud.getFechaSolicitud(), puesto, nombre, email);
                }

                private OrgCandidateData toOrgCandidateData(ProfesionalTIC profesional, boolean interesado) {
                        PerfilProfesional perfil = profesional == null ? null : profesional.getPerfilProfesional();
                        Long rawId = profesional == null ? null : profesional.getIdProfesional();
                        if (rawId == null) {
                                return null;
                        }
                        String id = rawId.toString();
                        String nombre = profesional == null
                                ? "UI"
                                : sanitizeText(profesional.getNombre(), "UI");
                        String resumen = buildOrgProfileSummary(perfil);
                        String disponibilidad = perfil == null
                                ? "N/A"
                                : sanitizeText(perfil.getDisponibilidad(), "N/A");
                        String match = buildMatchScore(rawId);
                        return new OrgCandidateData(id, nombre, resumen, disponibilidad, match, interesado);
                }

                private OrgFinalizedSolicitudData toFinalizedData(SolicitudReclutamiento solicitud) {
                        ProfesionalTIC profesional = solicitud.getProfesionalDestino();
                        String nombre = profesional == null ? "UI" : sanitizeText(profesional.getNombre(), "UI");
                        String email = profesional == null ? "sin correo" : sanitizeText(profesional.getEmail(), "sin correo");
                        String fecha = sanitizeText(solicitud.getFechaFinalizacion(), solicitud.getFechaSolicitud());
                        return new OrgFinalizedSolicitudData(fecha, nombre, email);
                }

                private String buildDirectOfferMessage(PerfilPuesto perfil, String observaciones) {
                        String descripcion = perfil == null ? "" : sanitizeText(perfil.getDescripcion(), "");
                        String obs = sanitizeText(observaciones, "");
                        if (!descripcion.isEmpty() && !obs.isEmpty()) {
                                return descripcion + " | " + obs;
                        }
                        return !descripcion.isEmpty() ? descripcion : obs;
                }

                private String buildCompanyMessage(UsuarioApp usuario) {
                        if (usuario == null) {
                                return "Empresa interesada en perfiles como el tuyo.";
                        }
                        String descripcion = sanitizeText(usuario.getDescripcionOrg(), "");
                        if (!descripcion.isEmpty()) {
                                return descripcion;
                        }
                        String perfiles = sanitizeText(usuario.getPerfilesBuscadosOrg(), "");
                        if (!perfiles.isEmpty()) {
                                return "Buscamos perfiles: " + perfiles;
                        }
                        return "Empresa interesada en perfiles como el tuyo.";
                }

                private String buildCompanySector(UsuarioApp usuario) {
                        if (usuario == null) {
                                return "General";
                        }
                        String perfiles = sanitizeText(usuario.getPerfilesBuscadosOrg(), "");
                        if (!perfiles.isEmpty()) {
                                return perfiles;
                        }
                        String descripcion = sanitizeText(usuario.getDescripcionOrg(), "");
                        if (!descripcion.isEmpty()) {
                                return descripcion;
                        }
                        return "General";
                }

                private String resolveCompanyLogo(String logoOrgPath, String name) {
                        String clean = sanitizeText(logoOrgPath, "");
                        if (!clean.isEmpty()) {
                                return clean;
                        }
                        return buildAvatarUrl(name);
                }

                private String buildOrgProfileSummary(PerfilProfesional perfil) {
                        if (perfil == null) {
                                return "Perfil sin detalles";
                        }
                        StringBuilder builder = new StringBuilder();
                        appendSimpleSummary(builder, sanitizeText(perfil.getEspecialidad(), ""));
                        appendSimpleSummary(builder, sanitizeText(perfil.getTecnologias(), ""));
                        appendSimpleSummary(builder, sanitizeText(perfil.getPreferencias(), ""));
                        return builder.length() == 0 ? "Perfil sin detalles" : builder.toString();
                }

                private void appendSimpleSummary(StringBuilder builder, String value) {
                        if (value == null || value.isBlank()) {
                                return;
                        }
                        if (builder.length() > 0) {
                                builder.append(" | ");
                        }
                        builder.append(value);
                }

                private String buildMatchScore(Long id) {
                        if (id == null) {
                                return "90%";
                        }
                        int score = 80 + (int) (id % 20);
                        return score + "%";
                }

                private String buildDescripcionOferta(String descripcion,
                                                      String empresa,
                                                      String sector,
                                                      String rangoSalarial,
                                                      String duracion,
                                                      String idioma) {
                        String base = sanitizeText(descripcion, "");
                        StringBuilder extra = new StringBuilder();
                        appendWithSeparator(extra, "Empresa cliente", empresa);
                        appendWithSeparator(extra, "Sector", sector);
                        appendWithSeparator(extra, "Rango salarial", rangoSalarial);
                        appendWithSeparator(extra, "Duracion", duracion);
                        appendWithSeparator(extra, "Idioma", idioma);
                        if (extra.length() == 0) {
                                return base.isEmpty() ? "" : base;
                        }
                        if (base.isEmpty()) {
                                return extra.toString();
                        }
                        return base + " | " + extra;
                }

                private String buildObservacionesSolicitud(String empresa,
                                                           String sector,
                                                           String rangoSalarial,
                                                           String duracion,
                                                           String idioma,
                                                           String filtroTecnico,
                                                           String filtroRemoto) {
                        StringBuilder builder = new StringBuilder();
                        appendWithSeparator(builder, "Empresa cliente", empresa);
                        appendWithSeparator(builder, "Sector", sector);
                        appendWithSeparator(builder, "Rango salarial", rangoSalarial);
                        appendWithSeparator(builder, "Duracion", duracion);
                        appendWithSeparator(builder, "Idioma", idioma);
                        if (filtroTecnico != null) {
                                appendWithSeparator(builder, "Filtro tecnico", "Si");
                        }
                        if (filtroRemoto != null) {
                                appendWithSeparator(builder, "Remoto", "Si");
                        }
                        return builder.toString();
                }

                private void appendWithSeparator(StringBuilder builder, String label, String value) {
                        String clean = sanitizeText(value, "");
                        if (clean.isEmpty()) {
                                return;
                        }
                        if (builder.length() > 0) {
                                builder.append(" | ");
                        }
                        builder.append(label).append(": ").append(clean);
                }

                private String buildInitials(String value) {
                        if (value == null || value.isBlank()) {
                                return "--";
                        }
                        String[] parts = value.trim().split("\\s+");
                        if (parts.length == 1) {
                                return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
                        }
                        String first = parts[0].substring(0, 1);
                        String second = parts[1].substring(0, 1);
                        return (first + second).toUpperCase();
                }

                private String buildAvatarUrl(String name) {
                        String safeName = name == null ? "Empresa" : name.trim().replace(" ", "+");
                        return "https://ui-avatars.com/api/?name=" + safeName + "&background=0f172a&color=ffffff&size=128";
                }

                private UsuarioApp getUsuarioAutenticado() {
                        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                        if (authentication == null || !authentication.isAuthenticated()) {
                                return null;
                        }
                        String email = authentication.getName();
                        if (email == null || "anonymousUser".equalsIgnoreCase(email)) {
                                return null;
                        }
                        try {
                                return usuarioAppService.getByEmail(email);
                        } catch (Exception ex) {
                                return null;
                        }
                }

                private String sanitizeText(String value, String fallback) {
                        if (value == null) {
                                return fallback;
                        }
                        String clean = value.trim();
                        return clean.isEmpty() ? fallback : clean;
                }

                private void populateOrgFormOptions(Model model) {
                        model.addAttribute("profesionalesDisponibles", getProfesionalesUiOptions());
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
                }

                private void populateOrgCandidateSearchOptions(Model model) {
                        model.addAttribute("especialidadOptions", List.of(
                                "Backend",
                                "Frontend",
                                "Data Engineering",
                                "Cloud",
                                "QA",
                                "DevOps",
                                "Ciberseguridad",
                                "Mobile",
                                "Full Stack",
                                "Redes"
                        ));
                        model.addAttribute("disponibilidadOptions", List.of(
                                "Inmediata",
                                "15 dias",
                                "1 mes",
                                "30 dias"
                        ));
                }

                private List<OrgCandidateMatchData> getOrgCandidateMatches(PerfilPuesto perfilPuesto) {
                        List<ProfesionalTIC> profesionales = profesionalTICRepository.findAll();
                        if (profesionales.isEmpty()) {
                                return List.of();
                        }

                        return profesionales.stream()
                                .filter(profesional -> profesional != null && profesional.getIdProfesional() != null)
                                .filter(profesional -> {
                                        PerfilProfesional perfil = profesional.getPerfilProfesional();
                                        return perfil == null || !Boolean.FALSE.equals(perfil.getVisible());
                                })
                                .map(profesional -> toOrgCandidateMatchData(profesional, perfilPuesto))
                                .sorted(Comparator.comparingInt(OrgCandidateMatchData::affinityScore).reversed())
                                .toList();
                }

                private OrgCandidateMatchData toOrgCandidateMatchData(ProfesionalTIC profesional, PerfilPuesto perfilPuesto) {
                        PerfilProfesional perfil = profesional.getPerfilProfesional();
                        String fullName = sanitizeText(profesional.getNombre(), "UI");
                        String specialty = perfil == null ? "General" : sanitizeText(perfil.getEspecialidad(), "General");
                        String technologies = perfil == null ? "" : sanitizeText(perfil.getTecnologias(), "");
                        String availability = perfil == null ? "N/A" : sanitizeText(perfil.getDisponibilidad(), "N/A");
                        String modalidad = sanitizeText(profesional.getModalidad(), "N/A");
                        int score = calculateAffinityScore(perfilPuesto, profesional);
                        return new OrgCandidateMatchData(profesional.getIdProfesional(), fullName, specialty, technologies, availability, modalidad, score);
                }

                private int calculateAffinityScore(PerfilPuesto perfilPuesto, ProfesionalTIC profesional) {
                        if (perfilPuesto == null || profesional == null) {
                                return 0;
                        }

                        PerfilProfesional perfilProfesional = profesional.getPerfilProfesional();

                        String jobSpecialty = normalizeText(sanitizeText(perfilPuesto.getEspecialidad(), ""));
                        String jobTechRaw = sanitizeText(perfilPuesto.getTecnologiasClave(), "");
                        String requiredAvailability = normalizeText(sanitizeText(perfilPuesto.getTipoIncorporacion(), ""));
                        boolean wantsRemote = "remoto".equalsIgnoreCase(normalizeText(sanitizeText(perfilPuesto.getModalidad(), "")));

                        String profSpecialty = normalizeText(sanitizeText(perfilProfesional == null ? null : perfilProfesional.getEspecialidad(), ""));
                        String profTech = normalizeText(sanitizeText(perfilProfesional == null ? null : perfilProfesional.getTecnologias(), ""));
                        String profAvailability = normalizeText(sanitizeText(perfilProfesional == null ? null : perfilProfesional.getDisponibilidad(), ""));
                        String profPreferencias = normalizeText(sanitizeText(perfilProfesional == null ? null : perfilProfesional.getPreferencias(), ""));
                        String profModalidad = normalizeText(sanitizeText(profesional.getModalidad(), ""));

                        int specialtyScore = 0;
                        if (!jobSpecialty.isEmpty() && !profSpecialty.isEmpty()) {
                                if (jobSpecialty.equals(profSpecialty)) {
                                        specialtyScore = 55;
                                } else if (profSpecialty.contains(jobSpecialty) || jobSpecialty.contains(profSpecialty)) {
                                        specialtyScore = 40;
                                }
                        }

                        int techScore = 0;
                        List<String> wantedTech = splitTechTokens(jobTechRaw);
                        if (!wantedTech.isEmpty() && !profTech.isEmpty()) {
                                int matched = 0;
                                for (String token : wantedTech) {
                                        String norm = normalizeText(token);
                                        if (!norm.isEmpty() && profTech.contains(norm)) {
                                                matched++;
                                        }
                                }
                                techScore = Math.round(35f * matched / wantedTech.size());
                        }

                        int remoteScore = 0;
                        if (wantsRemote) {
                                boolean profIsRemote = profModalidad.contains("remoto") || profPreferencias.contains("remoto");
                                remoteScore = profIsRemote ? 7 : 0;
                        }

                        int availabilityScore = 0;
                        if (!requiredAvailability.isEmpty()) {
                                int requiredRank = availabilityRank(requiredAvailability);
                                int profRank = availabilityRank(profAvailability);
                                int delta = profRank - requiredRank;
                                if (delta <= 0) {
                                        availabilityScore = 3;
                                } else if (delta == 1) {
                                        availabilityScore = 1;
                                }
                        }

                        int total = specialtyScore + techScore + remoteScore + availabilityScore;
                        if (total < 0) {
                                return 0;
                        }
                        return Math.min(total, 100);
                }

                private List<String> splitTechTokens(String tecnologiasClave) {
                        if (tecnologiasClave == null) {
                                return List.of();
                        }
                        String[] parts = tecnologiasClave.split(",");
                        List<String> tokens = new ArrayList<>();
                        for (String part : parts) {
                                if (part == null) {
                                        continue;
                                }
                                String token = part.trim();
                                if (!token.isEmpty()) {
                                        tokens.add(token);
                                }
                        }
                        return tokens;
                }

                private int availabilityRank(String value) {
                        String clean = normalizeText(sanitizeText(value, ""));
                        if (clean.contains("inmediata")) {
                                return 0;
                        }
                        if (clean.contains("15")) {
                                return 1;
                        }
                        if (clean.contains("30")) {
                                return 2;
                        }
                        if (clean.contains("1 mes") || clean.contains("un mes") || clean.contains("mes")) {
                                return 2;
                        }
                        return 99;
                }

                private String normalizeText(String value) {
                        if (value == null) {
                                return "";
                        }
                        return value
                                .trim()
                                .toLowerCase()
                                .replace("á", "a")
                                .replace("é", "e")
                                .replace("í", "i")
                                .replace("ó", "o")
                                .replace("ú", "u")
                                .replace("ü", "u")
                                .replace("ñ", "n");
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
