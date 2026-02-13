package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.RoleNegocioAreaPaisService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocioAreaPais;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping ("/api/v1/RolesxPais")
public class RolesNegocioAreaPaisController extends PController<RoleNegocioAreaPais, dtoRolesNegocioAreaPais,dtoRolesNegocioAreaPais,dtoRolesNegocioAreaPais, RoleNegocioAreaPaisService>
{
   
    
    @Override
    protected Class<dtoRolesNegocioAreaPais> getDTOClass() {
       return dtoRolesNegocioAreaPais.class;

    }

    @Override
    protected Class<RoleNegocioAreaPais> getTClass() {
       return RoleNegocioAreaPais.class;
    }





}
