package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.OpcionesUsuariosService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoOpcionesUsuarios;
import net.safgroup.java_controlls.controllers.extend.PController;

@RequestMapping("/api/v1/OpcionUsuarios")
@RestController
public class OpcionesUsuariosController
        extends PController<OpcionesUsuarios, dtoOpcionesUsuarios, dtoOpcionesUsuarios, dtoOpcionesUsuarios, OpcionesUsuariosService> {

    @Override
    protected Class<dtoOpcionesUsuarios> getDTOClass() {
        return dtoOpcionesUsuarios.class;
    }

    @Override
    protected Class<OpcionesUsuarios> getTClass() {
        return OpcionesUsuarios.class;
    }

}

