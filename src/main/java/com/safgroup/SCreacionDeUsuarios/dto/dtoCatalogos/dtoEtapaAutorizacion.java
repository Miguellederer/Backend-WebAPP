package com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoEtapaAutorizacion {

    private String id;
    private String tipoSolicitudId;
    private String rolnegocioId;
    private String autorizacionId;
    private String areaId;
    private String estadosSolId;
    private String nuevoEstadoId;
}
