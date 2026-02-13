package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import java.util.List;
import java.util.Optional;

@Repository
public interface IRoleAppRepository extends JpaRepository<RolesApp, String> {

    @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles (p.id, p.nombreRole, p.descripcion) FROM RolesApp p")
    List<dtoGetRoles> findAllAsDTO();

    Optional<RolesApp> findById(String id);


    Optional<RolesApp> findByNombreRole(String nombre);

    boolean existsByNombreRole(String nombreRole);


}
