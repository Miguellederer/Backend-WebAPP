package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;

@Repository
public interface ITipoSolicitudRepository extends JpaRepository<TipoSolicitud, String> {

   Optional<TipoSolicitud> findById(TipoSolicitud id);

}
