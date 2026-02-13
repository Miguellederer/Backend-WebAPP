package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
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
@Table(name = "solicitudActivos")
public class SolicitudActivos extends SuperClass{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "activosId")
    private String activosId;
    @ManyToOne
    @JoinColumn(name = "activosId", referencedColumnName = "id_activos", insertable = false, updatable = false)
    private Activos activos;

    @Column(name = "solicitudesId")
    private String solicitudId;
    @ManyToOne
    @JoinColumn(name = "solicitudesId", referencedColumnName = "id_solicitudes", insertable = false, updatable = false)
    private Solicitudes solicitudes;

}
