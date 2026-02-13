package com.safgroup.SCreacionDeUsuarios.dto.dtoSystem;

import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoPersonas {

    private String id;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String email;
    private String dpi;
    private Pais pais;
     
    

}
