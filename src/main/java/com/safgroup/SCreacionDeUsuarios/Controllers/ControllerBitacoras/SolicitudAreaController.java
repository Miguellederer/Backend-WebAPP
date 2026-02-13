package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudAreaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudArea;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/SolArea")
public class SolicitudAreaController
        extends PController<SolicitudArea, dtoSolicitudArea, dtoSolicitudArea, dtoSolicitudArea, SolicitudAreaService> {

    @Override
    protected Class<dtoSolicitudArea> getDTOClass() {
        return dtoSolicitudArea.class;
    }

    @Override
    protected Class<SolicitudArea> getTClass() {
        return SolicitudArea.class;
    }

}
