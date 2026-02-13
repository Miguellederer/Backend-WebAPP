package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudSociedades;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudSociedadesService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudSociedades;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/SolSociedades")
public class SolicitudSociedadesController extends
        PController<SolicitudSociedades, dtoSolicitudSociedades, dtoSolicitudSociedades, dtoSolicitudSociedades, SolicitudSociedadesService> {

    @Override
    protected Class<dtoSolicitudSociedades> getDTOClass() {
        return dtoSolicitudSociedades.class;
    }

    @Override
    protected Class<SolicitudSociedades> getTClass() {
        return SolicitudSociedades.class;
    }

}
