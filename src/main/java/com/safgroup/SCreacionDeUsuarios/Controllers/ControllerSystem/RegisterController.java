package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUsuarioPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoUsuarios;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/user")
public class RegisterController {

    private IUsuarioPlataformaRepository iUsuarioPlataformaRepository;
    private PasswordEncoder passwordEncoder;

    public RegisterController(IUsuarioPlataformaRepository iUsuarioPlataformaRepository,
            PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.iUsuarioPlataformaRepository = iUsuarioPlataformaRepository;
    }

    @PostMapping("/RegistroNewUsers")
    public ResponseEntity<String> registerUser(@RequestBody dtoUsuarios newUser) {
        dtoUsuarios nDtoUsuarios = new dtoUsuarios();
        Optional<UsuariosPlataforma> usuarioExistente = iUsuarioPlataformaRepository.findById(newUser.getUsuario());

        if (usuarioExistente.isPresent()) {
            return ResponseEntity.badRequest().body("El usuario que desea ingresar ya existe.");
        }

        UsuariosPlataforma usuario = new UsuariosPlataforma();
        usuario.setUsuario(newUser.getUsuario());
        usuario.setPassword(passwordEncoder.encode(newUser.getPassword()));
        iUsuarioPlataformaRepository.save(usuario);

        return new ResponseEntity<>("Registro exitoso del Nuevo usuario", HttpStatus.OK);

    }

}
