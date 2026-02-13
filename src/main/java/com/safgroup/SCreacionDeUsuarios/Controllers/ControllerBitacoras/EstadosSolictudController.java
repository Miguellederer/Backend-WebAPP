package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.EstadosSolicitud;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.EstadoSolicitudService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoEstadosSolicitud;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/EstadosSol")
public class EstadosSolictudController extends
        PController<EstadosSolicitud, dtoEstadosSolicitud, dtoEstadosSolicitud, dtoEstadosSolicitud, EstadoSolicitudService> {

    @Override
    protected Class<dtoEstadosSolicitud> getDTOClass() {
        return dtoEstadosSolicitud.class;
    }

    @Override
    protected Class<EstadosSolicitud> getTClass() {
        return EstadosSolicitud.class;
    }

}
