package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;

@Repository
public interface IRoleNegocioAreaPaisRepository extends JpaRepository<RoleNegocioAreaPais, String> {

      Optional<RoleNegocioAreaPais> findById(String id);

      // @Query("SELECT r FROM RoleNegocioAreaPais r JOIN FETCH r.area JOIN FETCH r.rolesNegocio WHERE r.id = :id")
      // Optional<RoleNegocioAreaPais> findByIdWithAreaAndRole(@Param("id") String id);

      

}
