package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPermisosRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IPermisosService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class PermisoService extends CommonService<Permisos, IPermisosRepository> implements IPermisosService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Permisos> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Permisos> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Permisos save(Permisos id) {
        return repo.save(id);
    }

    @Override
    public List<Permisos> listPermisos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listPermisos'");
    }

    @Override
    public Optional<Permisos> buscarPermisos(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPermisos'");
    }

    @Override
    public Permisos guardarPermiso(Permisos dtoPermisos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarPermiso'");
    }

    @Override
    public void deletePermiso(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePermiso'");
    }

    @Override
    public Permisos updatePermisos(String id, Permisos dtoPermisos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatePermisos'");
    }

}
