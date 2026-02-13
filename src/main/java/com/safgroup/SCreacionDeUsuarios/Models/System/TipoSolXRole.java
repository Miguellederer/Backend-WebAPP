package com.safgroup.SCreacionDeUsuarios.Models.System;

import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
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
@Table(name = "tipoSolxRole")
public class TipoSolXRole extends SuperClass {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(name = "id")
   private String id;

   @Column(name = "tipoSolId")
   private String tipoSolId;
   @ManyToOne
   @JoinColumn(name = "tipoSolId", referencedColumnName = "id_tipoSolicitud", insertable = false, updatable = false)
   private TipoSolicitud tipoSolicitud;

   @Column(name = "roleAppId")
   private String roleAppId;
   @ManyToOne
   @JoinColumn(name = "roleAppId", referencedColumnName = "id_role_app", insertable = false, updatable = false)
   private RolesApp rolesApp;

}
