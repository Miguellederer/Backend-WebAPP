package com.safgroup.SCreacionDeUsuarios.dto.dtoSystem;


import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class dtoMenus {

    
    private String id;
    private String name;
    private String ruta;
    private Integer orden;
    private String menuPadreId;
    private List<dtoMenus> hijos = new ArrayList<>();
  


    
}
