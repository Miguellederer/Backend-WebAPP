package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;


@Repository
public interface IMenusRepository extends JpaRepository<Menus, String> {

   Optional<Menus> findById(String id);

   List<Menus> findByRolesId(dtoMenus roleId);

   List<Menus> findByMenuPadreIsNull();

    // Obtener submenús de un menú padre
    List<Menus> findByMenuPadreId(String menuPadreId);



  

}
