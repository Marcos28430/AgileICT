package com.agileict.app.controller;

import com.agileict.app.model.SolicitudReclutamiento;
import com.agileict.app.model.UserType;
import com.agileict.app.model.UsuarioApp;
import com.agileict.app.repository.SolicitudReclutamientoRepository;
import com.agileict.app.service.UsuarioAppService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalNavigationModelAdvice {

    private final UsuarioAppService usuarioAppService;
    private final SolicitudReclutamientoRepository solicitudReclutamientoRepository;

    public GlobalNavigationModelAdvice(UsuarioAppService usuarioAppService,
                                       SolicitudReclutamientoRepository solicitudReclutamientoRepository) {
        this.usuarioAppService = usuarioAppService;
        this.solicitudReclutamientoRepository = solicitudReclutamientoRepository;
    }

    @ModelAttribute
    public void addOrgFinalizedSummary(org.springframework.ui.Model model) {
        model.addAttribute("orgFinalizedCount", 0);
        model.addAttribute("orgFinalizedSummaryLine", "Sin ofertas finalizadas");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return;
        }

        String email = authentication.getName();
        if (email == null || "anonymousUser".equalsIgnoreCase(email)) {
            return;
        }

        try {
            UsuarioApp usuario = usuarioAppService.getByEmail(email);
            if (usuario.getUserType() != UserType.ORG || usuario.getEmpresa() == null) {
                return;
            }

            Long empresaId = usuario.getEmpresa().getIdEmpresa();

                List<SolicitudReclutamiento> finalizadas = solicitudReclutamientoRepository
                    .findByEmpresa_IdEmpresaAndEstadoIgnoreCase(empresaId, "Finalizada")
                    .stream()
                    .sorted(Comparator.comparing(SolicitudReclutamiento::getIdSolicitud).reversed())
                    .toList();

            int totalFinalizadas = finalizadas.size();
            String resumen = totalFinalizadas == 0
                    ? "Sin ofertas finalizadas"
                    : finalizadas.stream()
                            .map(this::toSummaryItem)
                            .collect(Collectors.joining(" | "));

            model.addAttribute("orgFinalizedCount", totalFinalizadas);
            model.addAttribute("orgFinalizedSummaryLine", resumen);
        } catch (Exception ignored) {
            // Se mantienen los valores por defecto del resumen en navbar.
        }
    }

    private String toSummaryItem(SolicitudReclutamiento solicitud) {
        String fecha = sanitizeText(solicitud.getFechaFinalizacion(), "sin fecha");
        String nombre = solicitud.getProfesionalDestino() == null
                ? "UI sin nombre"
                : sanitizeText(solicitud.getProfesionalDestino().getNombre(), "UI sin nombre");
        String correo = solicitud.getProfesionalDestino() == null
                ? "sin correo"
                : sanitizeText(solicitud.getProfesionalDestino().getEmail(), "sin correo");
        return fecha + " · " + nombre + " (" + correo + ")";
    }

    private String sanitizeText(String value, String fallback) {
        if (value == null) {
            return fallback;
        }
        String clean = value.trim();
        return clean.isEmpty() ? fallback : clean;
    }
}
