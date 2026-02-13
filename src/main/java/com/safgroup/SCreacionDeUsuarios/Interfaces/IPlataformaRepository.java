package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPlataforma;
import java.util.List;
import java.util.Optional;

@Repository
public interface IPlataformaRepository extends JpaRepository<Plataforma, String> {

    @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPlataforma (p.id, p.descripcionPlataforma) FROM Plataforma p")
       List<dtoPlataforma> findAllAsDTO();

    Optional<Plataforma> findById(String id);

}
