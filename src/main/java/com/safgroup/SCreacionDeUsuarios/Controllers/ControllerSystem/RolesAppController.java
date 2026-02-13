package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IMenusRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPermisosRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleAppRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.RoleAppService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoRolesAppRespuesta;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesApp;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/RolesApp")
public class RolesAppController
    extends PController<RolesApp, dtoRolesAppRespuesta, dtoRolesApp, dtoRolesApp, RoleAppService> {

  private IPermisosRepository iPermisosRepository;
  private IRoleAppRepository iRoleAppRepository;
  private ModelMapper modelMapper;
  private RoleAppService roleAppService;
  private IMenusRepository iMenusRepository;

  public RolesAppController(IMenusRepository iMenusRepository, RoleAppService roleAppService,
      IPermisosRepository iPermisosRepository,
      IRoleAppRepository iRoleAppRepository,
      ModelMapper modelMapper) {
    this.iPermisosRepository = iPermisosRepository;
    this.iRoleAppRepository = iRoleAppRepository;
    this.modelMapper = modelMapper;
    this.roleAppService = roleAppService;
    this.iMenusRepository = iMenusRepository;
  }

  public ResponseEntity<Object> post(@RequestBody dtoRolesApp entityDTO) {

    Optional<RolesApp> existingRole = iRoleAppRepository.findByNombreRole(entityDTO.getNombreRole());
    if (existingRole.isPresent()) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El Rol ya se encuentra Registrado");
    }

    RolesApp roles = new RolesApp();
    roles.setNombreRole(entityDTO.getNombreRole());
    roles.setDescripcion(entityDTO.getDescripcion());

    // Obtener todos los menus por con los Ids
    List<String> menusId = entityDTO.getPermisos().stream()
        .map(dtoPermiso -> dtoPermiso.getMenuId())
        .collect(Collectors.toList());

    List<Menus> menus = menusId.isEmpty() ? new ArrayList<>() : iMenusRepository.findAllById(menusId);

    // Maperar los permisos
    List<Permisos> permisos = entityDTO.getPermisos().stream().map(dtoPermiso -> {
      Permisos permiso = new Permisos();
      permiso.setLeer(dtoPermiso.isLeer());
      permiso.setEscribir(dtoPermiso.isEscribir());
      permiso.setEliminar(dtoPermiso.isEliminar());
      permiso.setActualizar(dtoPermiso.isActualizar());
      permiso.setRolesApp(roles);

      // busco el menu correspondiente al permiso
      Menus menu = menus.stream()
          .filter(m -> m.getId().equals(dtoPermiso.getMenuId()))
          .findFirst()
          .orElseThrow(() -> new RuntimeException("Menu no encontrado"));

      if (menu != null) {
        permiso.setMenus(menu);
        permiso.setMenuId(menu.getId());
      }

      return permiso;
    }).collect(Collectors.toList());

    roles.setPermisos(permisos);

    iRoleAppRepository.save(roles);

    return ResponseEntity.status(HttpStatus.CREATED).body(entityDTO);
  }

  // Metodo Get para obtener Roles y sus permisos como Objeto ya que javacontrolls
  // // no mapea listas.
  @GetMapping("/RolesPermisos/{id}")
  public ResponseEntity<dtoGetRoles> getRolesById(@PathVariable String id) {
    Optional<dtoGetRoles> dtoRole = roleAppService.getRolesById(id);
    return dtoRole.map(ResponseEntity::ok).orElse(null);
  }

      //Endpoint para manejo de todas las entidades en dto

  @GetMapping("/AllRoles")
  public ResponseEntity<List<dtoGetRoles>> getAllRoles() {
    return ResponseEntity.ok(roleAppService.getAllRoles());
  }

  @Override
  protected Class<dtoRolesAppRespuesta> getDTOClass() {
    return dtoRolesAppRespuesta.class;
  }

  @Override
  protected Class<RolesApp> getTClass() {
    return RolesApp.class;
  }

}
