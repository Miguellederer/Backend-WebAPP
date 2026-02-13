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
@Table(name = "plataforma")
public class Plataforma extends SuperClass {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(name = "id_plataforma")
   private String id;

   @Column(name = "descripcion_plataforma")
   private String descripcionPlataforma;

}
