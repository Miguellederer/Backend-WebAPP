package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.PaisService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Pais")
public class PaisController extends PController<Pais, dtoPais, dtoPais, dtoPais, PaisService> {

    @Autowired
    private PaisService paisService;

    @Override
    protected Class<dtoPais> getDTOClass() {
        return dtoPais.class;
    }

    @Override
    protected Class<Pais> getTClass() {
        return Pais.class;
    }


    //Endpoint para manejo de todas las entidades en dto
   @GetMapping("/AllCountries")
     public ResponseEntity<List<dtoPais>> getAllPais() {
    return ResponseEntity.ok(paisService.getAllPais());
  }

}
