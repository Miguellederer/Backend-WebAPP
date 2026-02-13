package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IActivosRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IActivosService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoActivos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais;

import net.safgroup.java_controlls.services.CommonService;

@Service
public class ActivosService extends CommonService<Activos, IActivosRepository> implements IActivosService {

    public IActivosRepository iActivosRepository;

    ActivosService(IActivosRepository iActivosRepository) {
        this.iActivosRepository = iActivosRepository;
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Activos> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Activos> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Activos save(Activos id) {
        return repo.save(id);
    }

    public List<dtoActivos> getAllActivos(){
        return iActivosRepository.findAllAsDTO();
    }

    

    @Override
    public List<Activos> listActivos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listActivos'");
    }

    @Override
    public Optional<Activos> buscarActivos(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarActivos'");
    }

    @Override
    public Activos guardarActivos(Activos dtoActivos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarActivos'");
    }

    @Override
    public void deleteActivos(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteActivos'");
    }

    @Override
    public Activos updateActivos(String id, Activos dtoActivos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateActivos'");
    }

}
