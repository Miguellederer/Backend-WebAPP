package com.safgroup.SCreacionDeUsuarios.dto.dtoSystem;



import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoPermisos {

    private String id;
    private boolean leer;
    private boolean escribir;
    private boolean eliminar;
    private boolean actualizar;
    private String menuId;

}
