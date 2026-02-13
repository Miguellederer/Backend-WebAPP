package com.safgroup.SCreacionDeUsuarios.dto.Others;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoRespuestaPersona {

   private String id;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String dpi;
    private String email;
    private String usuario;
    private String pais;
    private String puesto;
    private String role;


   

}
