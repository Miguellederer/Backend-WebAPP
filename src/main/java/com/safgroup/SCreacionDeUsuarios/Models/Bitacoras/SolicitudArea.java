package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;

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
@Table(name = "solicitudArea")
public class SolicitudArea {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "solicitudId")
    private String solicitudId;
    @ManyToOne
    @JoinColumn(name = "solicitudId", referencedColumnName = "id_solicitudes", insertable = false, updatable = false)
    private Solicitudes solicitudes;

    @Column(name = "roleAreaPaisId")
    private String roleAreaPaisId;
    @ManyToOne
    @JoinColumn(name = "roleAreaPaisId", referencedColumnName = "id", insertable = false, updatable = false)
    private RoleNegocioAreaPais roleAreaId;

}
