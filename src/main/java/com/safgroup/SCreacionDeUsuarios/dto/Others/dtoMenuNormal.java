package com.safgroup.SCreacionDeUsuarios.dto.Others;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoMenuNormal {

    private String id;
    private String name;
    private String ruta;
    private Integer orden;
    private String menuPadreId;
    

}
