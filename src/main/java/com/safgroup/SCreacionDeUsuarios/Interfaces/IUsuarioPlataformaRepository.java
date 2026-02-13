package com.safgroup.SCreacionDeUsuarios.Interfaces;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPersonaUsuario;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsuarioPlataformaRepository extends JpaRepository<UsuariosPlataforma, String> {

    Optional<UsuariosPlataforma> findById(String id);

    UsuariosPlataforma findUserById(String id);

    Optional<UsuariosPlataforma> findByUsuario(String usuario); // Devuelve un objeto de la clase UsuarioPlataforma

}
