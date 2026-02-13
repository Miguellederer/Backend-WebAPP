package com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoTipoSolicitud {

    private String id;
    private String descripcion;
    private boolean estadoEjecucion;

}
