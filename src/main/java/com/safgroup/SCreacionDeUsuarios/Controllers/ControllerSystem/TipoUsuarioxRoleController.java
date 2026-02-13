package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.TipoSolXRole;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.TipoSolXRoleService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoTipoSolxRole;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/TipoSolxRole")
public class TipoUsuarioxRoleController extends
    PController<TipoSolXRole, dtoTipoSolxRole, dtoTipoSolxRole, dtoTipoSolxRole, TipoSolXRoleService> {

  @Override
  protected Class<dtoTipoSolxRole> getDTOClass() {
    return dtoTipoSolxRole.class;
  }

  @Override
  protected Class<TipoSolXRole> getTClass() {
    return TipoSolXRole.class;
  }

}
