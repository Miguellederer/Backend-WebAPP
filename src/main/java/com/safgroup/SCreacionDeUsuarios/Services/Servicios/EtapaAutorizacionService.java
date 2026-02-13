package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IEtapaAutorizacionRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.EtapaAutorizacion;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IEtapaAutorizacionService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class EtapaAutorizacionService extends CommonService<EtapaAutorizacion, IEtapaAutorizacionRepository>
        implements IEtapaAutorizacionService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EtapaAutorizacion> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EtapaAutorizacion> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public EtapaAutorizacion save(EtapaAutorizacion id) {
        return repo.save(id);
    }

    @Override
    public List<EtapaAutorizacion> listEtapaAutorizacion() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listEtapaAutorizacion'");
    }

    @Override
    public Optional<EtapaAutorizacion> buscarEtapaAutorizacion(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarEtapaAutorizacion'");
    }

    @Override
    public EtapaAutorizacion guardarEtapaAutorizacion(EtapaAutorizacion dtoEtapaAutorizacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarEtapaAutorizacion'");
    }

    @Override
    public void deleteEtapaAutorizacion(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteEtapaAutorizacion'");
    }

    @Override
    public EtapaAutorizacion updateEtapaAutorizacion(String id, EtapaAutorizacion dtoEtapaAutorizacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateEtapaAutorizacion'");
    }

}
