package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPaisRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPaisService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais;

import net.safgroup.java_controlls.services.CommonService;

@Service
public class PaisService extends CommonService<Pais, IPaisRepository> implements IPaisService {

    @Autowired
    private IPaisRepository iPaisRepository;

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pais> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pais> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Pais save(Pais id) {
        return repo.save(id);
    }


    //Metodo para llamar a todas entitys en formato DTO
    public List<dtoPais> getAllPais(){
        return iPaisRepository.findAllAsDTO();
    }


    @Override
    public List<Pais> listPais() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listPais'");
    }

    @Override
    public Optional<Pais> buscarPais(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPais'");
    }

    @Override
    public Pais guardarPais(Pais dtoPais) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarPais'");
    }

    @Override
    public void deletePais(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePais'");
    }

    @Override
    public Pais updatePais(String id, Pais dtoPais) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatePais'");
    }

}
