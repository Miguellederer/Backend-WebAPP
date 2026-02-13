package com.safgroup.SCreacionDeUsuarios.Interfaces;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;

@Repository
public interface IAllRolesRepository extends JpaRepository<RolesApp, String> {




}
