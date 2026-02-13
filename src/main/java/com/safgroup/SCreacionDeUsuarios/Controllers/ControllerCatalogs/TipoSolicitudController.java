package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.TIpoSolicitudService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoTipoSolicitud;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/TipSol")
public class TipoSolicitudController
      extends PController<TipoSolicitud, dtoTipoSolicitud, dtoTipoSolicitud, dtoTipoSolicitud, TIpoSolicitudService> {

   @Override
   protected Class<dtoTipoSolicitud> getDTOClass() {
      return dtoTipoSolicitud.class;
   }

   @Override
   protected Class<TipoSolicitud> getTClass() {
      return TipoSolicitud.class;
   }

}
