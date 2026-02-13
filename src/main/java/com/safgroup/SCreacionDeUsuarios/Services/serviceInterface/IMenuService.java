package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;

import net.safgroup.java_controlls.services.ICommonService;

public interface IMenuService extends ICommonService<Menus> {

    public List<Menus> listMenus();

    public Optional<Menus> buscarMenus(String id);

    public Menus saveMenus(Menus dtoOpcionRole);

    public void deleteMenus(String id);

    public Menus updateMenus(String id, Menus dtoMenus);

    List<Menus> obtenerMenusbyId(String rolId);

    void asignarMenuPadreAHijo (dtoMenus dto);



}
