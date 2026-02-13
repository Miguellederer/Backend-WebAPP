package com.safgroup.SCreacionDeUsuarios.dto.dtoSystem;

import java.util.List;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoRolesApp {

    private String id;
    private String nombreRole;
    private String descripcion;
    private List<dtoPermisos> permisos;

}
