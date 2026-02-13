package com.safgroup.SCreacionDeUsuarios.Interfaces;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;

import java.util.List;
import java.util.Optional;



@Repository
public interface IPermisosRepository extends JpaRepository<Permisos, String>{

    Optional<Permisos> findById(String id);

   



;




    



 
    


}
