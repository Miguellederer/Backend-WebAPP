package com.safgroup.SCreacionDeUsuarios.dto.Others;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoPermisosRespuesta {

    private String id;
    private boolean leer;
    private boolean escribir;
    private boolean eliminar;
    private boolean actualizar;
    private String roleAppId;
    private String nombreMenu;
    private String menuId;

}
