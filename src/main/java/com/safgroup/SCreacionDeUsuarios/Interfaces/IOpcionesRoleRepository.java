package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionRole;

public interface IOpcionesRoleRepository extends JpaRepository<OpcionRole, String> {

    Optional<OpcionRole> findById(String id);

}