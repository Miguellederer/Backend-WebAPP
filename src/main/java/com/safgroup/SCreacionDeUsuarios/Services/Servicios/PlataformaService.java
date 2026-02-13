package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPlataformaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPlataforma;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class PlataformaService extends CommonService<Plataforma, IPlataformaRepository> implements IPlataformaService {

    @Autowired
    private IPlataformaRepository iPlataformaRepository;

    public List<dtoPlataforma> getAllPlatform(){
        return iPlataformaRepository.findAllAsDTO();
    }


    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Plataforma> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Plataforma> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Plataforma save(Plataforma id) {
        return repo.save(id);
    }

    @Override
    public List<Plataforma> listPlataformas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listPlataformas'");
    }

    @Override
    public Optional<Plataforma> buscarPlataforma(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPlataforma'");
    }

    @Override
    public Plataforma guardarPlataforma(Plataforma dtoPlataforma) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarPlataforma'");
    }

    @Override
    public void deletePlataforma(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePlataforma'");
    }

    @Override
    public Plataforma updatePlataforma(String id, Plataforma dtoPlataforma) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatePlataforma'");
    }

}
