package com.safgroup.SCreacionDeUsuarios.Models.System;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* La clase Roles manejara todos los roles del sistema
* */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "roles")

public class RolesNegocio extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_roleNegocio")
    private String id;

    @Column(name = "nombre_role")
    private String nombreRole;

    @Column(name = "descripcion")
    private String descripcion;

}
