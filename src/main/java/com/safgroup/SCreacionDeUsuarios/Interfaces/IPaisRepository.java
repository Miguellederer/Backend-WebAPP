package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.List;
import java.util.Optional;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais;

@Repository
public interface IPaisRepository extends JpaRepository<Pais, String> {


       @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais (p.id, p.nombrePais) FROM Pais p")
       List<dtoPais> findAllAsDTO();

       Optional<Pais> findById(Pais id);

}
