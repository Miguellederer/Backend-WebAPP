package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import java.util.Optional;

@Repository
public interface IPersonaRepository extends JpaRepository<Personas, String> {

    Optional<Personas> findByDpi(String dpi);

    Optional<Personas> findById(String id);

    static boolean existsByDpi(String dpi) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existsByusername'");
    }

}
