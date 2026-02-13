package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISociedadesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISociedadesService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoSociedades;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SociedadesService extends CommonService<Sociedades, ISociedadesRepository> implements ISociedadesService {


    @Autowired
    private ISociedadesRepository iSociedadesRepository;

    public List<dtoSociedades> getAllSociety(){
        return iSociedadesRepository.findAllAsDTO();
    }


    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sociedades> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Sociedades> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Sociedades save(Sociedades id) {
        return repo.save(id);
    }

    @Override
    public List<Sociedades> listSociedades() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listSociedades'");
    }

    @Override
    public Optional<Sociedades> buscarSociedades(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSociedades'");
    }

    @Override
    public Sociedades guardarSociedades(Sociedades dtoSociedades) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarSociedades'");
    }

    @Override
    public void deleteSociedades(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSociedades'");
    }

    @Override
    public Sociedades updateSociedades(String id, Sociedades dtSociedades) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSociedades'");
    }
}
