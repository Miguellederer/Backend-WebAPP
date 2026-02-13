package com.safgroup.SCreacionDeUsuarios.Models.System;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "permisos")
public class Permisos {

    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_permisos")
    private String id;

    @Column(name = "leer")
    private boolean leer;

    @Column(name = "escribir")
    private boolean escribir;

    @Column(name = "eliminar")
    private boolean eliminar;

    @Column(name = "actualizar")
    private boolean actualizar;

    // @ManyToMany(mappedBy = "permisos")
    // private List<RolesApp> roles = new ArrayList<>();


    // @Column(name = "menusId", insertable=false, updatable=false)
    // private List<Menus> menus2;
    @Column(name = "menusId")
    private String menuId;
    
    @ManyToOne
    @JoinColumn(name ="menusId", referencedColumnName = "id", insertable = false, updatable = false)
    private Menus menus;

    @ManyToOne
    @JoinColumn(name = "rolesAppId")
    private RolesApp rolesApp;

    

}
