package com.safgroup.SCreacionDeUsuarios.Controllers.ControllerSystem;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.MenuService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;
import net.safgroup.java_controlls.controllers.extend.PController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;






@RestController
@RequestMapping("/api/v1/Menus")
public class MenuController extends PController<Menus, dtoMenus, dtoMenus, dtoMenus, MenuService> {

    @Autowired
    private MenuService menuService;

    @GetMapping("/rolesMenus/{id}")
    public ResponseEntity<List<Menus>> obtenerMenusporRole(@PathVariable String rolId) {
        List<Menus> menus = menuService.obtenerMenusbyId(rolId);
        return ResponseEntity.ok(menus);

    }


//  @GetMapping("/hijos/{menuPadreId}")
//   public ResponseEntity<List<dtoMenuPadre>> obtenerMenuPadre(@PathVariable String menuPadreId) {
//     List<dtoMenuPadre> menus = menuService.findByMenuPadreId(menuPadreId);
//     if(menus.isEmpty()){
//         return ResponseEntity.badRequest().build();
//     }

//         return ResponseEntity.ok(menus);
//   }

    @GetMapping("/Menushijos/{menuPadreId}")
    public ResponseEntity<List<dtoMenus>> getMenuhijos(@PathVariable String menuPadreId){
        List<dtoMenus> menus = menuService.getMenuPorRango(menuPadreId);
        return ResponseEntity.ok(menus);
    }
    

     @Override
    protected Class<dtoMenus> getDTOClass() {
        return dtoMenus.class;
    }

    @Override
    protected Class<Menus> getTClass() {
        return Menus.class;
    }

}
