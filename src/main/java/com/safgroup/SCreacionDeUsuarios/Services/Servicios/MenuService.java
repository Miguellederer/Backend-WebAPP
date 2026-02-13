package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IMenusRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IMenuService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class MenuService extends CommonService<Menus, IMenusRepository> implements IMenuService {

  public IMenusRepository iMenusRepository;
  public ModelMapper modelMapper;

  public MenuService(ModelMapper modelMapper, IMenusRepository iMenusRepository) {
    this.iMenusRepository = iMenusRepository;
    this.modelMapper = modelMapper;
  }


  // Metodo para asignar Menu Padre a un Menu Hijo
  @Override
  @Transactional
  public void asignarMenuPadreAHijo(dtoMenus dto) {
    Menus menuPadre = iMenusRepository.findById(dto.getMenuPadreId()).orElseThrow();
    Menus menuHijo = iMenusRepository.findById(dto.getId()).orElseThrow();

    Menus menus = modelMapper.map(dto, Menus.class);
    iMenusRepository.save(menus);
  }

  // Metodo para mostrar Menu Padre y Menus hijos por medio del Id del padre
  // public List<dtoMenuPadre> findByMenuPadreId(String menuPadreId) {
  // List<Menus> menuPadre = iMenusRepository.findByMenuPadreId(menuPadreId);

  // List<dtoMenuPadre> dtoMenusList = menuPadre.stream()
  // .map(menu -> modelMapper.map(menu, dtoMenuPadre.class)) // Mapeo de Menus a
  // dtoMenus
  // .collect(Collectors.toList());
  // return dtoMenusList;
  // }

  public List<dtoMenus> getMenuPorRango(String menuPadreId) {
    List<Menus> menus = iMenusRepository.findByMenuPadreId(menuPadreId); //buco los datos que contengan MenuPadreId como filtro

    //Convierto las entidades Menus a dtos
    return menus.stream().map(menu -> { 
      dtoMenus dto = modelMapper.map(menu, dtoMenus.class);
      dto.setMenuPadreId(menu.getMenuPadreId() != null ? menu.getMenuPadre().getId() : null); //Evito la referencia circular
      

      //obtengo a los menushijos sin incluir cualquier Menu Padre
      List<dtoMenus> hijos = getMenuPorRango(menu.getId());
      dto.setHijos(hijos);

      return dto; //Retorna el dto
    }).collect(Collectors.toList());


  }
    

  @Override
  @Transactional(readOnly = false)
  public void deleteById(String id) {
    repo.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Menus> findAll() {
    return repo.findAll();
  }

  @Override
  @Transactional(readOnly = true)
  public Optional<Menus> findById(String id) {
    return repo.findById(id);
  }

  @Override
  @Transactional
  public Menus save(Menus id) {
    return repo.save(id);
  }

  @Override
  public List<Menus> listMenus() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'listMenus'");
  }

  @Override
  public Optional<Menus> buscarMenus(String id) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'buscarMenus'");
  }

  @Override
  public Menus saveMenus(Menus dtoOpcionRole) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'saveMenus'");
  }

  @Override
  public void deleteMenus(String id) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deleteMenus'");
  }

  @Override
  public Menus updateMenus(String id, Menus dtoMenus) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateMenus'");
  }

  @Override
  public List<Menus> obtenerMenusbyId(String rolId) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtenerMenusbyId'");
  }

  public Object getMenuPorRango() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getMenuPorRango'");
  }

}