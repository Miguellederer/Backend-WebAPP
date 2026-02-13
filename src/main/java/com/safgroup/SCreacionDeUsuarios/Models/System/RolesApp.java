package com.safgroup.SCreacionDeUsuarios.Models.System;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GenerationType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "roles_app")
public class RolesApp extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_role_app")
    private String id;

    @Column(name = "nombre_role")
    private String nombreRole;

    @Column(name = "descripcion")
    private String descripcion;

    // @ManyToMany
    // @JoinTable(name = "rolesApp_permisos", joinColumns = @JoinColumn(name =
    // "roleApp_id"), inverseJoinColumns = @JoinColumn(name = "permisos_id"))
    // private List<Permisos> permisos = new ArrayList<>();

    // @ManyToMany
    // @JoinTable(name = "rolesApp_permisos", joinColumns = @JoinColumn(name =
    // "roleApp_id"), inverseJoinColumns = @JoinColumn(name = "permisos_id"))
    // private List<Permisos> permisos = new ArrayList<>();

    @OneToMany(mappedBy = "rolesApp", cascade = CascadeType.ALL)
    private List<Permisos> permisos = new ArrayList<>();

    @ManyToMany(mappedBy = "roles")
    private List<Menus> menus = new ArrayList<>();

    // public void setPermisos(List<Permisos> permisos) {
    //     this.permisos.clear();
    //     if (permisos != null) {
    //         this.permisos.addAll(permisos);
    //         permisos.forEach(permiso -> permiso.setRolesApp(this));
    //     }

    }


