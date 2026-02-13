package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.List;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos;

@Repository
public interface ISolicitudActivosRepository extends JpaRepository<SolicitudActivos, String> {

      Optional<SolicitudActivos> findById(String id);

}
