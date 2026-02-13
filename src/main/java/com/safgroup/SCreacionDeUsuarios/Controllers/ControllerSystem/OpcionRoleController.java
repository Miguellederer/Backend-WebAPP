package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionRole;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.OpcionRoleService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoOpcionRole;
import net.safgroup.java_controlls.controllers.extend.PController;

@RequestMapping("/api/v1/OpcionRoles")
@RestController
public class OpcionRoleController
        extends PController<OpcionRole, dtoOpcionRole, dtoOpcionRole, dtoOpcionRole, OpcionRoleService> {

    @Override
    protected Class<dtoOpcionRole> getDTOClass() {
        return dtoOpcionRole.class;
    }

    @Override
    protected Class<OpcionRole> getTClass() {
        return OpcionRole.class;
    }

}
