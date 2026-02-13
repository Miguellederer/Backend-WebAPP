package com.safgroup.SCreacionDeUsuarios.Models.System;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "menus")
public class Menus extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "orden")
    private Integer orden;

    @Column(name = "nombre")
    private String name;

    @Column(name = "ruta")
    private String ruta;


    @Column(name = "menuPadreId")
    private String menuPadreId;
    @ManyToOne
    @JoinColumn(name = "menuPadreId", referencedColumnName = "id", insertable = false, updatable = false)
    private Menus menuPadre;

    @OneToMany(mappedBy = "menuPadre", cascade = CascadeType.ALL)
    private List<Menus> menusHijos = new ArrayList<>();

    
    @ManyToMany
    @JoinTable(name = "rolApp_menu", joinColumns = @JoinColumn(name = "id"), inverseJoinColumns = @JoinColumn(name = "id_role_app"))
    private List<RolesApp> roles = new ArrayList<>();

    // @ManyToMany
    // @JoinTable(name = "menus_permisos", joinColumns = @JoinColumn(name = "menus_id"), inverseJoinColumns = @JoinColumn(name = "permisos_id"))
    // private List<Permisos> permisos = new ArrayList<>();

}
