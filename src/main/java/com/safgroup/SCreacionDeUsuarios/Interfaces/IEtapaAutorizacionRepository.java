package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.EtapaAutorizacion;
import java.util.Optional;

@Repository
public interface IEtapaAutorizacionRepository extends JpaRepository<EtapaAutorizacion, String> {

    Optional<EtapaAutorizacion> findById(String id);

}
