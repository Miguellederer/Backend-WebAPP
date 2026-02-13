package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudSociedades;

@Repository
public interface ISolicitudSociedadesRepository extends JpaRepository<SolicitudSociedades, String> {

    Optional<SolicitudSociedades> findById(String id);

}
