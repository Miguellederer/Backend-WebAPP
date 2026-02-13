package com.safgroup.SCreacionDeUsuarios.dto.Others;


import java.sql.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class dtoPersonaUsuario {

    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String dpi;
    private String email;
    private String usuario;
    private String password;
    private String pais;
    private String puesto;
    private boolean estado;
    private String role;




}
