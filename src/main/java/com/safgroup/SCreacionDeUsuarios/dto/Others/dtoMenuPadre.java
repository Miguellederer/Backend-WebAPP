package com.safgroup.SCreacionDeUsuarios.dto.Others;

import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoMenuPadre {

    private dtoMenus menuPadre;
    private String id;
    private String name;
    private String ruta;
    private String menuPadreId;
    



}
