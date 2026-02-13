package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoActivos;
import java.util.List;
import java.util.Optional;

@Repository
public interface IActivosRepository extends JpaRepository<Activos, String> {

      @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoActivos (p.id, p.descripcion) FROM Activos p")
       List<dtoActivos> findAllAsDTO();

        Optional<Activos> findById(String id);

}
