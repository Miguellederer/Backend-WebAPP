package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudActivosService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudActivos;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/SolActivos")
public class SolicitudActivosController extends
        PController<SolicitudActivos, dtoSolicitudActivos, dtoSolicitudActivos, dtoSolicitudActivos, SolicitudActivosService> {

    @Override
    protected Class<dtoSolicitudActivos> getDTOClass() {
        return dtoSolicitudActivos.class;
    }

    @Override
    protected Class<SolicitudActivos> getTClass() {
        return SolicitudActivos.class;
    }

}
