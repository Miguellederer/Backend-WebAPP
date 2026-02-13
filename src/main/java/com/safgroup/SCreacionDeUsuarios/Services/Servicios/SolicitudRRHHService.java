package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRRHHRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudRRHH;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudRRHHService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SolicitudRRHHService extends CommonService<SolicitudRRHH, ISolicitudesRRHHRepository>
        implements ISolicitudRRHHService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SolicitudRRHH> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolicitudRRHH> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public SolicitudRRHH save(SolicitudRRHH id) {
        return repo.save(id);
    }

    @Override
    public List<SolicitudRRHH> listSolicitudRRHH() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listSolicitudRRHH'");
    }

    @Override
    public Optional<SolicitudRRHH> buscarSolicitudRRHH(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSolicitudRRHH'");
    }

    @Override
    public SolicitudRRHH guardarSolicitudRRHH(SolicitudRRHH dtoSolicitudRRHH) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarSolicitudRRHH'");
    }

    @Override
    public void deleteSolicitudRRHH(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSolicitudRRHH'");
    }

    @Override
    public SolicitudRRHH updateSolicitudRRHH(String id, SolicitudRRHH SolicitudRRHH) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSolicitudRRHH'");
    }

}
