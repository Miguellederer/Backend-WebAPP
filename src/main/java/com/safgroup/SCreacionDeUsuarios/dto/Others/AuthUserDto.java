package com.safgroup.SCreacionDeUsuarios.dto.Others;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Data
@Getter
@Setter
@AllArgsConstructor
public class AuthUserDto {

    private String id;
    private String usuario;
    private String primerNombre;
    private String primerApellido;
    private String role;
    private String email;
    private String token;
    private List<dtoMenusPermisos> menus = new ArrayList<>();


}
