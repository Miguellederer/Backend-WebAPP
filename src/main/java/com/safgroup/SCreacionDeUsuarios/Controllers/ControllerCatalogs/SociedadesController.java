package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.SociedadesService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoSociedades;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Sociedades")
public class SociedadesController
        extends PController<Sociedades, dtoSociedades, dtoSociedades, dtoSociedades, SociedadesService> {

    @Autowired
    private SociedadesService sociedadesService;

    @GetMapping("/AllSocieties")
    public ResponseEntity<List<dtoSociedades>> getAllSociety() {
        return ResponseEntity.ok(sociedadesService.getAllSociety());
    }

    @Override
    protected Class<dtoSociedades> getDTOClass() {
        return dtoSociedades.class;
    }

    @Override
    protected Class<Sociedades> getTClass() {
        return Sociedades.class;
    }

}
