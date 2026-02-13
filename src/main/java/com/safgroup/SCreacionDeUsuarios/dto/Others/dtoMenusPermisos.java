package com.safgroup.SCreacionDeUsuarios.dto.Others;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class dtoMenusPermisos {

    private String id;
    private String menuPadreId;
    private String name;
    private String ruta;
    private Integer orden;
    private Boolean leer;
    private Boolean escribir;
    private Boolean eliminar;
    private Boolean actualizar;
    private List<dtoMenusPermisos> hijos = new ArrayList<>();

}
