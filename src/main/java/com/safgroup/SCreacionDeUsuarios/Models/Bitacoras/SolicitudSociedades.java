package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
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
@Table(name = "solicitudSociedades")
public class SolicitudSociedades {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "sociedadesId")
    private String sociedadesId;
    @ManyToOne
    @JoinColumn(name = "sociedadesId", referencedColumnName = "id_sociedades", insertable = false, updatable = false)
    private Sociedades sociedades;

    @Column(name = "solicitudesId")
    private String solicitudId;
    @ManyToOne
    @JoinColumn(name = "solicitudesId", referencedColumnName = "id_solicitudes", insertable = false, updatable = false)
    private Solicitudes solicitudes;

}
