package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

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
@Table(name = "tipoSolicitudRRHH")
public class TipoSolicitudRRHH {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    private String descripcion;

}
