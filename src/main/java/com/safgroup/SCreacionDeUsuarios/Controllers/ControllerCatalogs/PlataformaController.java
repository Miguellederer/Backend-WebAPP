package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.PlataformaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPlataforma;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Plataforma")
public class PlataformaController
        extends PController<Plataforma, dtoPlataforma, dtoPlataforma, dtoPlataforma, PlataformaService> {

    @Autowired
    private PlataformaService plataformaService;

    @GetMapping("/AllPlatform")
    public ResponseEntity<List<dtoPlataforma>> getAllPlatform() {
        return ResponseEntity.ok(plataformaService.getAllPlatform());
    }

    @Override
    protected Class<dtoPlataforma> getDTOClass() {
        return dtoPlataforma.class;
    }

    @Override
    protected Class<Plataforma> getTClass() {
        return Plataforma.class;
    }

}
