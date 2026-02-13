package com.safgroup.SCreacionDeUsuarios.dto.Others;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class dtoGetRoles {

    private String id;
    private String nombreRole;
    private String descripcion;

}
