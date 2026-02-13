package com.safgroup.SCreacionDeUsuarios.Models.Catalogos;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;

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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tipoSolicitud")
public class TipoSolicitud extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_tipoSolicitud")
    private String id;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "estado_ejecucion")
    private boolean estadoEjecucion;

}
