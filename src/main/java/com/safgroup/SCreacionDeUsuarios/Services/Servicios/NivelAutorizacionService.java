package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.INivelAutorizacionRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.NivelAutorizacion;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.INivelAutorizacionService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class NivelAutorizacionService extends CommonService<NivelAutorizacion, INivelAutorizacionRepository>
        implements INivelAutorizacionService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NivelAutorizacion> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NivelAutorizacion> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public NivelAutorizacion save(NivelAutorizacion id) {
        return repo.save(id);
    }

    @Override
    public List<NivelAutorizacion> listNivelAutorizacions() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listNivelAutorizacions'");
    }

    @Override
    public Optional<NivelAutorizacion> buscarNivelAutorizacion(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarNivelAutorizacion'");
    }

    @Override
    public NivelAutorizacion guardNivelAutorizacion(NivelAutorizacion dtoNivelAutorizacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardNivelAutorizacion'");
    }

    @Override
    public void deleteNivelAutorizacion(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteNivelAutorizacion'");
    }

    @Override
    public NivelAutorizacion updateNivelAutorizacion(String id, NivelAutorizacion dtoNivelAutorizacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateNivelAutorizacion'");
    }

}
