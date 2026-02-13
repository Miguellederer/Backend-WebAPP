package com.safgroup.SCreacionDeUsuarios.Models.System;

import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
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
@Table(name = "Role_Negocio_Area_Pais")
public class RoleNegocioAreaPais {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id;

    @Column(name = "puestoId")
    private String puestoId;
    @ManyToOne
    @JoinColumn(name = "puestoId", referencedColumnName = "id_roleNegocio", insertable = false, updatable = false)
    private RolesNegocio rolesNegocio;

    @Column(name = "paisId")
    private String paisId;
    @ManyToOne
    @JoinColumn(name = "paisId", referencedColumnName = "id_pais", insertable = false, updatable = false)
    private Pais pais;

    @Column(name = "areaId")
    private String areaId;
    @ManyToOne
    @JoinColumn(name = "areaId", referencedColumnName = "id_area", insertable = false, updatable = false)
    private Area area;

}
