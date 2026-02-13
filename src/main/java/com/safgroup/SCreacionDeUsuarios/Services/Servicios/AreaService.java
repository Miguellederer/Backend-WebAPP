package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IAreaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IAreaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoActivos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoArea;

import net.safgroup.java_controlls.services.CommonService;

@Service
public class AreaService extends CommonService<Area, IAreaRepository> implements IAreaService {

    @Autowired
    private IAreaRepository iAreaRepository;

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Area> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Area> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Area save(Area id) {
        return repo.save(id);
    }

     public List<dtoArea> getAllAreas(){
        return iAreaRepository.findAllAsDTO();
    }


    @Override
    public List<Area> listArea() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listArea'");
    }

    @Override
    public Optional<Area> buscarArea(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarArea'");
    }

    @Override
    public Area guardarArea(Area dtoArea) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarArea'");
    }

    @Override
    public void deleteArea(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteArea'");
    }

    @Override
    public Area updateArea(String id, Area dtoArea) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateArea'");
    }

}
