package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios;

@Repository
public interface IOpcionUsuarioRepository extends JpaRepository<OpcionesUsuarios, String> {

     Optional<OpcionesUsuarios> findById(String id);

}
