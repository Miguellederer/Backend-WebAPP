package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "solicitudrrhh")
public class SolicitudRRHH {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_solicitudRRHH")
    private String id;

    @ManyToOne
    @JoinColumn(name = "solicitud_id", referencedColumnName = "id_solicitudes")
    private Solicitudes solicitudes;

    @ManyToOne
    @JoinColumn(name = "tipo_solicitud_rrhh_id", referencedColumnName = "id")
    private TipoSolicitudRRHH tipoSolicitudRRHH;

    private int totaldías;
    private int diasGozados;
    private int diasDisponibles;
    private int diasSolicitados;

    @Temporal(TemporalType.DATE)
    private Date fechaInicio;

    @Temporal(TemporalType.DATE)
    private Date fechaFinalizacion;

}
