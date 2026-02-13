package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.EtapaAutorizacion;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.EtapaAutorizacionService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoEtapaAutorizacion;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/EtapaAuth")
public class EtapaAutorizacionController extends
        PController<EtapaAutorizacion, dtoEtapaAutorizacion, dtoEtapaAutorizacion, dtoEtapaAutorizacion, EtapaAutorizacionService> {

    @Override
    protected Class<dtoEtapaAutorizacion> getDTOClass() {
        return dtoEtapaAutorizacion.class;
    }

    @Override
    protected Class<EtapaAutorizacion> getTClass() {
        return EtapaAutorizacion.class;
    }

}
