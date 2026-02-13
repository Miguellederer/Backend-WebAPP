package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPaisRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPersonaRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleAppRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleNegocioRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUsuarioPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPersonaUsuarioService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPersonaUsuario;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class PersonaUsuarioService extends CommonService<Personas, IPersonaRepository>implements IPersonaUsuarioService {

    private IPersonaRepository iPersonaRepository;
    private IUsuarioPlataformaRepository iUsuarioPlataformaRepository;
    private PasswordEncoder passwordEncoder;
    private IPaisRepository iPaisRepo;
    private IRoleNegocioRepository iRoleNegocioRepository;
    private IRoleAppRepository iRoleAppRepository;

    public PersonaUsuarioService(IRoleAppRepository iRoleAppRepository, IRoleNegocioRepository iRoleNegocioRepository,
            IPaisRepository iPaisRepo, IPersonaRepository iPersonaRepository,
            IUsuarioPlataformaRepository iUsuarioPlataformaRepository, PasswordEncoder passwordEncoder) {
        this.iPersonaRepository = iPersonaRepository;
        this.iUsuarioPlataformaRepository = iUsuarioPlataformaRepository;
        this.passwordEncoder = passwordEncoder;
        this.iPaisRepo = iPaisRepo;
        this.iRoleNegocioRepository = iRoleNegocioRepository;
        this.iRoleAppRepository = iRoleAppRepository;
    }

    @Override
    @Transactional
    public void CrearPersonaUsuario(dtoPersonaUsuario newPersonaUsuario) {
        Optional<Personas> personaExistente = iPersonaRepository.findByDpi(newPersonaUsuario.getDpi());
        Optional<Pais> pais = iPaisRepo.findById(newPersonaUsuario.getPais());
        Optional<RolesNegocio> roles = iRoleNegocioRepository.findById(newPersonaUsuario.getPuesto());
        Optional<RolesApp> rolesApp = iRoleAppRepository.findById(newPersonaUsuario.getRole());

        if (personaExistente.isPresent()) {
            throw new IllegalArgumentException("La persona que desea ingresar ya existe.");
        }

        // Crear la persona
        Personas personas = new Personas();
        personas.setId(UUID.randomUUID().toString());
        personas.setPrimerNombre(newPersonaUsuario.getPrimerNombre());
        personas.setSegundoNombre(newPersonaUsuario.getSegundoNombre());
        personas.setPrimerApellido(newPersonaUsuario.getPrimerApellido());
        personas.setSegundoApellido(newPersonaUsuario.getSegundoApellido());
        personas.setEmail(newPersonaUsuario.getEmail());
        personas.setDpi(newPersonaUsuario.getDpi());
        personas.setPais(pais.get());
        personas.setPuesto(roles.get());
        iPersonaRepository.save(personas);

        UsuariosPlataforma usuario = new UsuariosPlataforma();
        usuario.setUsuario(newPersonaUsuario.getUsuario());
        usuario.setEstado(true);
        usuario.setPassword(passwordEncoder.encode(newPersonaUsuario.getPassword()));
        usuario.setPersona(personas);
        usuario.setRole(rolesApp.get());
        iUsuarioPlataformaRepository.save(usuario);

    }

    @Override
    public List<Personas> listPersonas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listPersonas'");
    }

    @Override
    public Optional<Personas> buscarActivos(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarActivos'");
    }

    @Override
    public Personas guardarpPersonas(Personas newPersonaUsuario) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarpPersonas'");
    }

    @Override
    public void deletePersonas(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePersonas'");
    }

    @Override
    public Personas updatPersonas(String id, Personas dtoPersonaUsuario) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatPersonas'");
    }

    @Override
    public UsuariosPlataforma updateUsuario(String id, UsuariosPlataforma dtoPersonaUsuario) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateUsuario'");
    }

   
}