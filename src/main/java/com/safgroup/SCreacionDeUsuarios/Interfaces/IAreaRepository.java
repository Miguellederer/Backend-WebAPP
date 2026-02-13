package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.List;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoArea;

@Repository
public interface IAreaRepository extends JpaRepository<Area, String> {

      @Query("SELECT new com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoArea (p.id, p.nombreArea) FROM Area p")
       List<dtoArea> findAllAsDTO();

    Optional<Area> findById(String id);

}
