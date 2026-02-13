package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerCatalogs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.AreaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoArea;
import net.safgroup.java_controlls.controllers.extend.PController;

@RestController
@RequestMapping("/api/v1/Areas")
public class AreaController extends PController<Area, dtoArea, dtoArea, dtoArea, AreaService> {

    @Autowired
    private AreaService areaService;

    @GetMapping("/AllAreas")
     public ResponseEntity<List<dtoArea>> getAllAreas() {
        return ResponseEntity.ok(areaService.getAllAreas());
  }

  @Override
  protected Class<dtoArea> getDTOClass() {
    return dtoArea.class;
  }

  @Override
  protected Class<Area> getTClass() {
    return Area.class;
  }

}
