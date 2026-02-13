package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.Security.JwtSecurity;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.PersonaUsuarioService;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.UsuarioService;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IUsuarioService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.AuthUserDto;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoMenusPermisos;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoRespuesta;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoUserjwt;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoUsuarios;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/Auth")
public class LoginController {

   private final JwtSecurity jwtSecurity;
   private final PasswordEncoder passwordEncoder;
   private final UsuarioService usuarioService;
   private ModelMapper modelMapper;
   private final PersonaUsuarioService pService;

   public LoginController(PersonaUsuarioService pService, ModelMapper modelMapper, UsuarioService usuarioService,
         JwtSecurity jwtSecurity,
         PasswordEncoder passwordEncoder) {
      this.jwtSecurity = jwtSecurity;
      this.passwordEncoder = passwordEncoder;
      this.usuarioService = usuarioService;
      this.modelMapper = modelMapper;
      this.pService = pService;

   }

   @PostMapping("/Login")
   public ResponseEntity<Object> login(@RequestBody dtoUsuarios loginDtoUsuarios) {

      UsuariosPlataforma usuario = usuarioService.findByUsuario(loginDtoUsuarios.getUsuario()).orElse(null);

      if (usuario == null) {

         return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario no existe en la Base de Datos");
      }

      if (!passwordEncoder.matches(loginDtoUsuarios.getPassword(), usuario.getPassword())) {
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña Incorrecta");

      }

      // convierto una lista de permisos a una lista de dtos
      // obtengo el rol del usuario, sus permisos y se convierten en una lista
      List<dtoMenusPermisos> menus = usuario.getRole().getPermisos()
            .stream()
            .map(p -> this.modelMapper.map(p, dtoMenusPermisos.class))
            .toList(); // convierte todo de vuelta a una lista

      Map<String, dtoMenusPermisos> map = new HashMap<>(); // inicio del Mapa vacío con un String y un objeto
      menus.stream().forEach(l -> {
         if (map.containsKey(l.getId())) { // Valido que contenga el Id del permisos correspondiente
            dtoMenusPermisos menuExistente = map.get(l.getId());
            menuExistente.setLeer(menuExistente.getLeer() || l.getLeer()); // se setean los valores de los permisos
            menuExistente.setEscribir(menuExistente.getEscribir() || l.getEscribir());
            menuExistente.setActualizar(menuExistente.getActualizar() || l.getActualizar());
            menuExistente.setEliminar(menuExistente.getEliminar() || l.getEliminar());
         } else {
            map.put(l.getId(), l); // si no se tiene el id lo agrega al mapa
         }
      });

      // construccion el arbol de menus
      List<dtoMenusPermisos> othersMenus = new ArrayList<>(map.values());
          othersMenus.forEach(l -> {
         List<dtoMenusPermisos> hijos = new ArrayList<>();
         hijos = menus.stream().filter(
               g -> g.getMenuPadreId() != null && !g.getMenuPadreId().isBlank() &&
                     g.getMenuPadreId().equals(l.getId()))
               .sorted(Comparator.comparing(dtoMenusPermisos::getOrden))
               .toList();
         l.setHijos(hijos);
      });

      othersMenus = othersMenus.stream().filter(g->g.getMenuPadreId()== null).toList();
      usuario.setFailslogin(0);
      usuario.setEstado(true);
      String token = jwtSecurity.generateJwtToken(new dtoUserjwt(usuario.getId(), usuario.getUsuario()));
      usuarioService.save(usuario);

      AuthUserDto respuesta = new AuthUserDto(
      usuario.getId(), 
      usuario.getUsuario(), 
      usuario.getPersona().getPrimerNombre(), 
      usuario.getPersona().getPrimerApellido(),
      usuario.getRole().getNombreRole(),
      usuario.getPersona().getEmail(),
      token, 
      othersMenus);
      return new ResponseEntity<>(respuesta, HttpStatus.OK);
   }

   @GetMapping("/login")
   public void login(HttpServletResponse response) throws IOException {
      response.sendRedirect("/oauth2/authorization/microsoft");
   }
}
