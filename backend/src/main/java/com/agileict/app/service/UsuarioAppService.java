package com.agileict.app.service;

import com.agileict.app.dto.RegistroOrgDto;
import com.agileict.app.dto.RegistroUIDto;
import com.agileict.app.dto.EditarPerfilOrgDto;
import com.agileict.app.dto.EditarPerfilUIDto;
import com.agileict.app.exception.EmailYaExisteException;
import com.agileict.app.model.Empresa;
import com.agileict.app.model.PerfilProfesional;
import com.agileict.app.model.ProfesionalTIC;
import com.agileict.app.model.UserType;
import com.agileict.app.model.UsuarioApp;
import com.agileict.app.repository.UsuarioAppRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioAppService implements UserDetailsService {

    private final UsuarioAppRepository usuarioAppRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UsuarioAppService(UsuarioAppRepository usuarioAppRepository,
                             BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.usuarioAppRepository = usuarioAppRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public UsuarioApp registrarUI(RegistroUIDto dto) {
        String emailNormalizado = normalizeEmail(dto.getEmail());
        validarEmailDisponible(emailNormalizado);

        String passwordEncoded = bCryptPasswordEncoder.encode(dto.getPassword());

        PerfilProfesional perfilProfesional = new PerfilProfesional();
        perfilProfesional.setEspecialidad(dto.getEspecialidad());
        perfilProfesional.setDisponibilidad(dto.getDisponibilidad());
        perfilProfesional.setTitulacion("");
        perfilProfesional.setTecnologias("");
        perfilProfesional.setPreferencias("");
        perfilProfesional.setVisible(Boolean.TRUE);

        ProfesionalTIC profesional = new ProfesionalTIC();
        profesional.setNombre(dto.getNombre());
        profesional.setNif(dto.getNif());
        profesional.setEmail(emailNormalizado);
        profesional.setPasswordHash(passwordEncoded);
        profesional.setTelefono(dto.getTelefono());
        profesional.setModalidad(dto.getModalidad());
        profesional.setPerfilProfesional(perfilProfesional);

        UsuarioApp usuarioApp = new UsuarioApp();
        usuarioApp.setEmail(emailNormalizado);
        usuarioApp.setPassword(passwordEncoded);
        usuarioApp.setUserType(UserType.UI);
        usuarioApp.setProfesional(profesional);

        return usuarioAppRepository.save(usuarioApp);
    }

    public UsuarioApp registrarOrg(RegistroOrgDto dto) {
        String emailNormalizado = normalizeEmail(dto.getEmail());
        validarEmailDisponible(emailNormalizado);

        String passwordEncoded = bCryptPasswordEncoder.encode(dto.getPassword());

        Empresa empresa = new Empresa();
        empresa.setNombre(dto.getNombreOrganizacion());
        empresa.setEmail(emailNormalizado);
        empresa.setCif(dto.getCif());
        empresa.setPasswordHash(passwordEncoded);

        UsuarioApp usuarioApp = new UsuarioApp();
        usuarioApp.setEmail(emailNormalizado);
        usuarioApp.setPassword(passwordEncoded);
        usuarioApp.setUserType(UserType.ORG);
        usuarioApp.setEmpresa(empresa);

        return usuarioAppRepository.save(usuarioApp);
    }

    public UsuarioApp getByEmail(String email) {
        String emailNormalizado = normalizeEmail(email);
        return usuarioAppRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado."));
    }

    @Transactional
    public UsuarioApp actualizarPerfilUi(String email, EditarPerfilUIDto dto, String fotoUiPath) {
        UsuarioApp usuario = getByEmail(email);

        if (usuario.getUserType() != UserType.UI) {
            throw new IllegalStateException("Solo usuarios UI pueden actualizar este perfil.");
        }

        usuario.setNombreUi(dto.getNombreUi());
        usuario.setExperienciaLaboral(dto.getExperienciaLaboral());
        usuario.setDetalleAcademico(dto.getDetalleAcademico());
        usuario.setDescripcionUi(dto.getDescripcionUi());

        if (fotoUiPath != null) {
            usuario.setFotoUiPath(fotoUiPath);
        }

        return usuario;
    }

    @Transactional
    public UsuarioApp actualizarPerfilOrg(String email, EditarPerfilOrgDto dto, String logoOrgPath) {
        UsuarioApp usuario = getByEmail(email);

        if (usuario.getUserType() != UserType.ORG) {
            throw new IllegalStateException("Solo usuarios ORG pueden actualizar este perfil.");
        }

        usuario.setPerfilesBuscadosOrg(dto.getPerfilesBuscadosOrg());
        usuario.setDescripcionOrg(dto.getDescripcionOrg());

        if (logoOrgPath != null) {
            usuario.setLogoOrgPath(logoOrgPath);
        }

        return usuario;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String emailNormalizado = normalizeEmail(email);

        UsuarioApp usuario = usuarioAppRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado."));

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getUserType().name()))
        );
    }

    private void validarEmailDisponible(String email) {
        if (usuarioAppRepository.findByEmail(email).isPresent()) {
            throw new EmailYaExisteException(email);
        }
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
