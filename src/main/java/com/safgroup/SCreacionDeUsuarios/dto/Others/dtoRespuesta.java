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
public class dtoRespuesta {


    private String id;
    private String usuario;
    private String token;
    private List<dtoMenusPermisos> menu = new ArrayList<>();


}
