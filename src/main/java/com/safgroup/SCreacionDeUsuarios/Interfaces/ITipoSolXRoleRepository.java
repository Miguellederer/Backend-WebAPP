package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.TipoSolXRole;


@Repository
public interface ITipoSolXRoleRepository extends JpaRepository<TipoSolXRole, String> {

     Optional<TipoSolXRole> findById(String id);

}
