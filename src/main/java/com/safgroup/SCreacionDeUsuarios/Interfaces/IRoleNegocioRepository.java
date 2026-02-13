package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocio;
import java.util.List;
import java.util.Optional;

@Repository
public interface IRoleNegocioRepository extends JpaRepository<RolesNegocio, String> {

    Optional<RolesNegocio> findById(String id);

     @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocio (p.id, p.nombreRole, p.descripcion) FROM RolesNegocio p")
      List<dtoRolesNegocio> findAllAsDTO();

}
