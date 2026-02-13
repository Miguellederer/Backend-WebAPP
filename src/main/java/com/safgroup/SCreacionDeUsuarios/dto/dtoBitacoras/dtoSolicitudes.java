package com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoSolicitudes {

    private String id;
    private LocalDate fechaSolicitud; //formato YYYY-MM-DD
    private String observaciones;
    private String usuarioId;
    private String estadoId;
    private String paisId;
    private String tipoId;
    private String personaId;


}
