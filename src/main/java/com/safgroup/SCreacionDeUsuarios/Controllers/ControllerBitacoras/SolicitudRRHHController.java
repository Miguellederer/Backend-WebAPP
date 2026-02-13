package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudRRHH;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudRRHHService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudRRHH;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/SolicitudRRHH")
public class SolicitudRRHHController
        extends PController<SolicitudRRHH, dtoSolicitudRRHH, dtoSolicitudRRHH, dtoSolicitudRRHH, SolicitudRRHHService> {

    @Override
    protected Class<dtoSolicitudRRHH> getDTOClass() {
        return dtoSolicitudRRHH.class;
    }

    @Override
    protected Class<SolicitudRRHH> getTClass() {
        return SolicitudRRHH.class;
    }

}
