package com.safgroup.SCreacionDeUsuarios.dto.Others;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoRolesAppRespuesta {

    private String id;
    private String nombreRole;
    private String descripcion;
    private List<dtoPermisosRespuesta> permisos;

}
