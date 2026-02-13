package com.safgroup.SCreacionDeUsuarios.Models.System;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "personas")
public class Personas extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_persona")
    private String id;

    @Column(name = "primer_nombre")
    private String primerNombre;

    @Column(name = "segundo_nombre")
    private String segundoNombre;

    @Column(name = "primer_apellido")
    private String primerApellido;

    @Column(name = "segundo_apellido")
    private String segundoApellido;

    @Column(name = "DPI")
    private String dpi;

    @Column(name = "email")
    private String email;

    @ManyToOne
    @JoinColumn(name = "pais_id", referencedColumnName = "id_pais")
    private Pais pais;

    @ManyToOne
    @JoinColumn(name = "roleNegocio_id", referencedColumnName = "id_roleNegocio")
    private RolesNegocio puesto;

    @OneToOne(mappedBy = "persona") // Relación bidireccional
    private UsuariosPlataforma usuario;
}
