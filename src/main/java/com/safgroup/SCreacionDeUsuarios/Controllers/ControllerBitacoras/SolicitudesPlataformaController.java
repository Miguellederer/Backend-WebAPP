package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerBitacoras;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudPlataforma;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SolicitudPlataformaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudPlataforma;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/SolPlataforma")
public class SolicitudesPlataformaController extends
        PController<SolicitudPlataforma, dtoSolicitudPlataforma, dtoSolicitudPlataforma, dtoSolicitudPlataforma, SolicitudPlataformaService> {

    @Override
    protected Class<dtoSolicitudPlataforma> getDTOClass() {
        return dtoSolicitudPlataforma.class;
    }

    @Override
    protected Class<SolicitudPlataforma> getTClass() {
        return SolicitudPlataforma.class;
    }

}
