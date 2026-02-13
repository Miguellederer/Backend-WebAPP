package com.safgroup.SCreacionDeUsuarios.Models.System;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;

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
@Table(name = "opcionxRole")
public class OpcionRole extends SuperClass{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "roleappId")
    private String roleappId;
    @ManyToOne
    @JoinColumn(name = "roleappId", referencedColumnName = "id_role_app", insertable = false, updatable = false)
    private RolesApp rolesApp;

    @Column(name = "opcionesId")
    private String opcionesId;
    @ManyToOne
    @JoinColumn(name = "opcionesId", referencedColumnName = "id_opcion", insertable = false, updatable = false)
    private OpcionesUsuarios opciones;

}
