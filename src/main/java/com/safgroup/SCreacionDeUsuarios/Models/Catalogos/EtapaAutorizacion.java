package com.safgroup.SCreacionDeUsuarios.Models.Catalogos;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.EstadosSolicitud;
import com.safgroup.SCreacionDeUsuarios.Models.System.NivelAutorizacion;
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
@Table(name = "etapaAutorizacion")
public class EtapaAutorizacion extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_etapaAutorizacion")
    private String id;

    @Column(name = "tipoSolicitud_id")
    private String tipoSolicitudId;
    @ManyToOne
    @JoinColumn(name = "tipoSolicitud_id", referencedColumnName = "id_tipoSolicitud", insertable = false, updatable = false)
    private TipoSolicitud tipoSolicitud;

    @Column(name = "rolnegocioId")
    private String rolnegocioId;
    @ManyToOne
    @JoinColumn(name = "rolnegocioId", referencedColumnName = "id", insertable = false, updatable = false)
    private RoleNegocioAreaPais roleNegocioAreaPais;

    @Column(name = "autorizacion_id")
    private String autorizacionId;
    @ManyToOne
    @JoinColumn(name = "autorizacion_id", referencedColumnName = "id_Autorizacion", insertable = false, updatable = false)
    private NivelAutorizacion nivelAutorizacion;

    @Column(name = "area_id")
    private String areaId;
    @ManyToOne
    @JoinColumn(name = "area_id", referencedColumnName = "id_area", insertable = false, updatable = false)
    private Area area;

    @Column(name = "estado_sol_id")
    private String estadosSolId;
    @ManyToOne
    @JoinColumn(name = "estado_sol_id", referencedColumnName = "id_estados", insertable = false, updatable = false)
    private EstadosSolicitud estadosSolicitud;

    @Column(name = "nuevo_estado_id")
    private String nuevoEstadoId;
    @ManyToOne
    @JoinColumn(name = "nuevo_estado_id", referencedColumnName = "id_estados", insertable = false, updatable = false)
    private EstadosSolicitud nuevoEstado;
}
