package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.PersonaService;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.PersonaUsuarioService;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.UsuarioService;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPersonaUsuarioService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoFindPersona;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoFindUser;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPersonaUsuario;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoRespuestaPersona;
import net.safgroup.java_controlls.controllers.extend.PController;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/persona")
public class PersonasRegister
        extends PController<Personas, dtoRespuestaPersona, dtoPersonaUsuario, dtoPersonaUsuario, PersonaUsuarioService> {

    private IPersonaUsuarioService iPersonaUsuarioService;
    private UsuarioService usuarioService;
    private ModelMapper modelMapper;
    private PersonaService personaService;

    public PersonasRegister(PersonaService personaService, ModelMapper modelMapper, UsuarioService usuarioService,
            IPersonaUsuarioService iPersonaUsuarioService) {
        this.iPersonaUsuarioService = iPersonaUsuarioService;
        this.usuarioService = usuarioService;
        this.modelMapper = modelMapper;
        this.personaService = personaService;
    }

    // se tomo como el DPI como identificador de una persona existente en la BD
    @PostMapping("/NewPersona")
    public ResponseEntity<Object> registerNewPersona(@RequestBody dtoPersonaUsuario newPersonas) {
        try {
            iPersonaUsuarioService.CrearPersonaUsuario(newPersonas);
            return ResponseEntity.status(HttpStatus.CREATED).body(newPersonas);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/ConsultaUsuario/{id}")
    public ResponseEntity<?> findById(@PathVariable String id) {
        Optional<UsuariosPlataforma> usuario = usuarioService.findById(id);
        if (usuario.isPresent()) {
            dtoFindUser usuariodto = modelMapper.map(usuario.get(), dtoFindUser.class);
            return ResponseEntity.ok(usuariodto);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("");
        }
    }

    @GetMapping("/ConsultaPersona/{id}")
    public ResponseEntity<?> findByIdpersona(@PathVariable String id) {
        Optional<Personas> personas = personaService.findById(id);
        if (personas.isPresent()) {
            dtoFindPersona personadto = modelMapper.map(personas.get(), dtoFindPersona.class);
            return ResponseEntity.ok(personadto);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("");
        }
    }

    @Override
    protected Class<dtoRespuestaPersona> getDTOClass() {
        return dtoRespuestaPersona.class;
    }

    @Override
    protected Class<Personas> getTClass() {
        return Personas.class;
    }

}
