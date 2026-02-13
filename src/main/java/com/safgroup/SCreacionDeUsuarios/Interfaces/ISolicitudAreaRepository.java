package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea;

@Repository
public interface ISolicitudAreaRepository extends JpaRepository<SolicitudArea, String> {

    Optional<SolicitudArea> findById(String id);

}
