package com.safgroup.SCreacionDeUsuarios.Models.Bitacoras;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.time.LocalDate;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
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
@Table(name = "solicitudes")
public class Solicitudes extends SuperClass {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_solicitudes")
    private String id;

    @Column(name = "fecha_solicitud")
    private LocalDate fechaSolicitud;

    @Column(name = "observaciones")
    private String observaciones;

    @Column(name = "usuario_creador")
    private String usuarioId;
    @ManyToOne
    @JoinColumn(name = "usuario_creador", referencedColumnName = "id_usuarios", insertable = false, updatable = false)
    private UsuariosPlataforma usuario;

    @Column(name = "estado_solicitud")
    private String estadoId;
    @ManyToOne
    @JoinColumn(name = "estado_solicitud", referencedColumnName = "id_estados", insertable = false, updatable = false)
    private EstadosSolicitud estado;

    @Column(name = "pais_id")
    private String paisId;
    @ManyToOne
    @JoinColumn(name = "pais_id", referencedColumnName = "id_pais", insertable = false, updatable = false)
    private Pais pais;

    @Column(name = "persona_id")
    private String personaId;
    @ManyToOne
    @JoinColumn(name = "persona_id", referencedColumnName = "id_persona", insertable = false, updatable = false)
    private Personas personas;

    @Column(name = "tipoSolicitud_id")
    private String tipoId;
    @ManyToOne
    @JoinColumn(name = "tipoSolicitud_id", referencedColumnName = "id_tipoSolicitud", insertable = false, updatable = false)
    private TipoSolicitud tipo;

    // Otros atributos y métodos

    public boolean isPresent() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isPresent'");
    }

}
