package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.NivelAutorizacion;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.NivelAutorizacionService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoNivelesAutorizacion;
import net.safgroup.java_controlls.controllers.extend.PController;

@RequestMapping("/api/v1/NivelAuth")
@RestController
public class NivelAutorizacionController extends
      PController<NivelAutorizacion, dtoNivelesAutorizacion, dtoNivelesAutorizacion, dtoNivelesAutorizacion, NivelAutorizacionService> {

   @Override
   protected Class<dtoNivelesAutorizacion> getDTOClass() {
      return dtoNivelesAutorizacion.class;
   }

   @Override
   protected Class<NivelAutorizacion> getTClass() {
      return NivelAutorizacion.class;
   }

}
