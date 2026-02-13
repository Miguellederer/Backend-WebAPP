package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.ActivosService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoActivos;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Activos")
public class ActivosController extends PController<Activos, dtoActivos, dtoActivos, dtoActivos, ActivosService> {

    @Autowired
    public ActivosService activosService;

    @Override
    protected Class<dtoActivos> getDTOClass() {
        return dtoActivos.class;
    }

    @Override
    protected Class<Activos> getTClass() {
        return Activos.class;
    }

     @GetMapping("/AllActivos")
     public ResponseEntity<List<dtoActivos>> getAllActivos() {
        return ResponseEntity.ok(activosService.getAllActivos());
  }

}
