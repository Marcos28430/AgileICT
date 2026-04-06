package com.agileict.app.controller;

import com.agileict.app.dto.EditarPerfilOrgDto;
import com.agileict.app.dto.EditarPerfilUIDto;
import com.agileict.app.model.UserType;
import com.agileict.app.model.UsuarioApp;
import com.agileict.app.service.LocalFileStorageService;
import com.agileict.app.service.UsuarioAppService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/perfil")
public class PerfilController {

    private final UsuarioAppService usuarioAppService;
    private final LocalFileStorageService localFileStorageService;

    public PerfilController(UsuarioAppService usuarioAppService,
                            LocalFileStorageService localFileStorageService) {
        this.usuarioAppService = usuarioAppService;
        this.localFileStorageService = localFileStorageService;
    }

    @GetMapping("/editar")
    public String getEditarPerfil(@RequestParam(value = "ok", required = false) String ok,
                                  Model model) {
        UsuarioApp usuario = getUsuarioAutenticado();
        model.addAttribute("userType", usuario.getUserType().name().toLowerCase());
        model.addAttribute("emailUsuario", usuario.getEmail());
        model.addAttribute("guardadoOk", ok != null);

        if (usuario.getUserType() == UserType.UI) {
            if (!model.containsAttribute("editarPerfilUIDto")) {
                model.addAttribute("editarPerfilUIDto", mapUiDto(usuario));
            }
        } else {
            if (!model.containsAttribute("editarPerfilOrgDto")) {
                model.addAttribute("editarPerfilOrgDto", mapOrgDto(usuario));
            }
        }

        return "pages/view-perfil";
    }

    @PostMapping("/editar/ui")
    public String postEditarPerfilUi(@Valid @ModelAttribute("editarPerfilUIDto") EditarPerfilUIDto dto,
                                     BindingResult bindingResult,
                                     @RequestParam(value = "fotoUiFile", required = false) MultipartFile fotoUiFile,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        UsuarioApp usuario = getUsuarioAutenticado();
        if (usuario.getUserType() != UserType.UI) {
            return "redirect:/perfil/editar";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("userType", "ui");
            model.addAttribute("emailUsuario", usuario.getEmail());
            return "pages/view-perfil";
        }

        try {
            String fotoPath = localFileStorageService.storeImage(fotoUiFile, "profiles/ui");
            usuarioAppService.actualizarPerfilUi(usuario.getEmail(), dto, fotoPath);
            redirectAttributes.addAttribute("ok", "1");
            return "redirect:/perfil/editar";
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("fotoUiActual", "fotoUiActual.invalid", ex.getMessage());
            model.addAttribute("userType", "ui");
            model.addAttribute("emailUsuario", usuario.getEmail());
            return "pages/view-perfil";
        }
    }

    @PostMapping("/editar/org")
    public String postEditarPerfilOrg(@Valid @ModelAttribute("editarPerfilOrgDto") EditarPerfilOrgDto dto,
                                      BindingResult bindingResult,
                                      @RequestParam(value = "logoOrgFile", required = false) MultipartFile logoOrgFile,
                                      Model model,
                                      RedirectAttributes redirectAttributes) {
        UsuarioApp usuario = getUsuarioAutenticado();
        if (usuario.getUserType() != UserType.ORG) {
            return "redirect:/perfil/editar";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("userType", "org");
            model.addAttribute("emailUsuario", usuario.getEmail());
            return "pages/view-perfil";
        }

        try {
            String logoPath = localFileStorageService.storeImage(logoOrgFile, "profiles/org");
            usuarioAppService.actualizarPerfilOrg(usuario.getEmail(), dto, logoPath);
            redirectAttributes.addAttribute("ok", "1");
            return "redirect:/perfil/editar";
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("logoOrgActual", "logoOrgActual.invalid", ex.getMessage());
            model.addAttribute("userType", "org");
            model.addAttribute("emailUsuario", usuario.getEmail());
            return "pages/view-perfil";
        }
    }

    private UsuarioApp getUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return usuarioAppService.getByEmail(authentication.getName());
    }

    private EditarPerfilUIDto mapUiDto(UsuarioApp usuario) {
        EditarPerfilUIDto dto = new EditarPerfilUIDto();
        dto.setNombreUi(usuario.getNombreUi() == null ? "" : usuario.getNombreUi());
        dto.setExperienciaLaboral(usuario.getExperienciaLaboral());
        dto.setDetalleAcademico(usuario.getDetalleAcademico());
        dto.setDescripcionUi(usuario.getDescripcionUi());
        dto.setFotoUiActual(usuario.getFotoUiPath());
        return dto;
    }

    private EditarPerfilOrgDto mapOrgDto(UsuarioApp usuario) {
        EditarPerfilOrgDto dto = new EditarPerfilOrgDto();
        dto.setPerfilesBuscadosOrg(usuario.getPerfilesBuscadosOrg() == null ? "" : usuario.getPerfilesBuscadosOrg());
        dto.setDescripcionOrg(usuario.getDescripcionOrg());
        dto.setLogoOrgActual(usuario.getLogoOrgPath());
        return dto;
    }
}
