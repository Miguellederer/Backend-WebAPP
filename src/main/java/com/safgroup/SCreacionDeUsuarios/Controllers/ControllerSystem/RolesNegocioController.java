package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.RolesNegocioService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocio;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/RolesNegocio")
public class RolesNegocioController
    extends PController<RolesNegocio, dtoRolesNegocio, dtoRolesNegocio, dtoRolesNegocio, RolesNegocioService> {

  @Autowired
  private RolesNegocioService rolesNegocioService;

  @Override
  protected Class<dtoRolesNegocio> getDTOClass() {
    return dtoRolesNegocio.class;
  }

  @Override
  protected Class<RolesNegocio> getTClass() {
    return RolesNegocio.class;
  }

    //Endpoint para manejo de todas las entidades en dto

  @GetMapping("/AllPuestos")
  public ResponseEntity<List<dtoRolesNegocio>> getAllRoles() {
    return ResponseEntity.ok(rolesNegocioService.getAllRoles());
  }


}
