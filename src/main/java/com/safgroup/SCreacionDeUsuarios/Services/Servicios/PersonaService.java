package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPersonaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPersonaService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class PersonaService extends CommonService<Personas, IPersonaRepository> implements IPersonaService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Personas> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Personas> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Personas save(Personas id) {
        return repo.save(id);
    }

    @Override
    public List<Personas> listPersonas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listPersonas'");
    }

    @Override
    public Optional<Personas> buscarPersonas(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPersonas'");
    }

    @Override
    public Personas guardarPersonas(Personas dtoPersonas) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarPersonas'");
    }

    @Override
    public void deletePersonas(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePersonas'");
    }

    @Override
    public Personas updatePersonas(String id, Personas dtPersonas) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatePersonas'");
    }
}
