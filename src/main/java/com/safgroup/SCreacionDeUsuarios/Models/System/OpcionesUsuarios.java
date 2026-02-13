package com.safgroup.SCreacionDeUsuarios.Models.System;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "opcionesUsuarios")
public class OpcionesUsuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_opcion")
    private String id;

    @Column(name = "nombre_opcion")
    private String nombreOpcion;

}
