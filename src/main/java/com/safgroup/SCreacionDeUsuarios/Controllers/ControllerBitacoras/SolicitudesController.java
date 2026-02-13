package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudes;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Solicitudes")
public class SolicitudesController
    extends PController<Solicitudes, dtoSolicitudes, dtoSolicitudes, dtoSolicitudes, SolicitudService> {

  @Override
  protected Class<dtoSolicitudes> getDTOClass() {
    return dtoSolicitudes.class;
  }

  @Override
  protected Class<Solicitudes> getTClass() {
    return Solicitudes.class;
  }

}
