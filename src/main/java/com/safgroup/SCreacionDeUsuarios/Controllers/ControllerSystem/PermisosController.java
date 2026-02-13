package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPermisosService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPermisosRespuesta;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoPermisos;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Permisos")
public class PermisosController extends PController<Permisos, dtoPermisosRespuesta, dtoPermisos, dtoPermisos, IPermisosService> {

    @Override
    protected Class<dtoPermisosRespuesta> getDTOClass() {
        return dtoPermisosRespuesta.class;
    }

    @Override
    protected Class<Permisos> getTClass() {
        return Permisos.class;
    }

}
