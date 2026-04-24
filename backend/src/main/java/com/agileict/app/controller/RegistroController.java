package com.agileict.app.controller;

import com.agileict.app.dto.RegistroOrgDto;
import com.agileict.app.dto.RegistroUIDto;
import com.agileict.app.exception.EmailYaExisteException;
import com.agileict.app.model.UsuarioApp;
import com.agileict.app.service.UsuarioAppService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final UsuarioAppService usuarioAppService;

    public RegistroController(UsuarioAppService usuarioAppService) {
        this.usuarioAppService = usuarioAppService;
    }

    @GetMapping("/ui")
    public String getRegistroUi(Model model) {
        model.addAttribute("registroUIDto", new RegistroUIDto());
        cargarOpcionesRegistroUi(model);
        return "pages/registro";
    }

    @PostMapping("/ui")
    public String postRegistroUi(@Valid @ModelAttribute("registroUIDto") RegistroUIDto registroUIDto,
                                 BindingResult bindingResult,
                                 Model model,
                                 HttpServletRequest request) {
        cargarOpcionesRegistroUi(model);

        if (bindingResult.hasErrors()) {
            return "pages/registro";
        }

        try {
            UsuarioApp usuario = usuarioAppService.registrarUI(registroUIDto);
            autoLogin(request, usuario);
            return "redirect:/dashboard-ui";
        } catch (EmailYaExisteException ex) {
            bindingResult.rejectValue("email", "email.exists", ex.getMessage());
            return "pages/registro";
        }
    }

    @GetMapping("/org")
    public String getRegistroOrg(Model model) {
        model.addAttribute("registroOrgDto", new RegistroOrgDto());
        cargarOpcionesRegistroOrg(model);
        return "pages/registro-org";
    }

    @PostMapping("/org")
    public String postRegistroOrg(@Valid @ModelAttribute("registroOrgDto") RegistroOrgDto registroOrgDto,
                                  BindingResult bindingResult,
                                  Model model,
                                  HttpServletRequest request) {
        cargarOpcionesRegistroOrg(model);

        if (bindingResult.hasErrors()) {
            return "pages/registro-org";
        }

        try {
            UsuarioApp usuario = usuarioAppService.registrarOrg(registroOrgDto);
            autoLogin(request, usuario);
            return "redirect:/dashboard";
        } catch (EmailYaExisteException ex) {
            bindingResult.rejectValue("email", "email.exists", ex.getMessage());
            return "pages/registro-org";
        }
    }

    private void autoLogin(HttpServletRequest request, UsuarioApp user) {
        UserDetails userDetails = usuarioAppService.loadUserByUsername(user.getEmail());
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(auth);
        HttpSession session = request.getSession(true);
        session.setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                SecurityContextHolder.getContext());
    }

    private void cargarOpcionesRegistroUi(Model model) {
        model.addAttribute("tipo", "ui");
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
    }

    private void cargarOpcionesRegistroOrg(Model model) {
        model.addAttribute("tipo", "org");
        model.addAttribute("modalidadSeleccionada", null);
        model.addAttribute("perfilInteresOptions", List.of(
                "Backend Java",
                "Frontend",
                "Data Engineering",
                "Cloud",
                "QA Automation",
                "DevOps"
        ));
    }
}
