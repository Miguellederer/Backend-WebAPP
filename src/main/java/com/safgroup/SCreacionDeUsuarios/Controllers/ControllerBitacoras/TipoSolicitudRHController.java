package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.TipoSolicitudRRHH;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.TipoSolicitudRRHHService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudRRHH;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/TipoSolRH")
public class TipoSolicitudRHController extends
    PController<TipoSolicitudRRHH, dtoSolicitudRRHH, dtoSolicitudRRHH, dtoSolicitudRRHH, TipoSolicitudRRHHService> {

  @Override
  protected Class<dtoSolicitudRRHH> getDTOClass() {
    return dtoSolicitudRRHH.class;
  }

  @Override
  protected Class<TipoSolicitudRRHH> getTClass() {
    return TipoSolicitudRRHH.class;
  }

}
