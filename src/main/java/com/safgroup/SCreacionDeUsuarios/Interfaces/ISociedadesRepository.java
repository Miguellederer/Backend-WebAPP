package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoSociedades;
import java.util.List;
import java.util.Optional;

@Repository
public interface ISociedadesRepository extends JpaRepository<Sociedades, String> {

    @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoSociedades (p.id, p.descripcion) FROM Sociedades p")
       List<dtoSociedades> findAllAsDTO();

    Optional<Sociedades> findById(String id);

}
