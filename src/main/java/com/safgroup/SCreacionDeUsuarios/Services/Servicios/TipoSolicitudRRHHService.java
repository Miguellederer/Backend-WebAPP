package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ITipoSolicitudRRHHRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.TipoSolicitudRRHH;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ITipoSolicitudRHService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class TipoSolicitudRRHHService extends CommonService<TipoSolicitudRRHH, ITipoSolicitudRRHHRepository>
        implements ITipoSolicitudRHService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoSolicitudRRHH> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TipoSolicitudRRHH> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public TipoSolicitudRRHH save(TipoSolicitudRRHH id) {
        return repo.save(id);
    }

    @Override
    public List<TipoSolicitud> listTipoSolicitud() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listTipoSolicitud'");
    }

    @Override
    public Optional<TipoSolicitud> buscarTipoSolicitud(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarTipoSolicitud'");
    }

    @Override
    public TipoSolicitud guardarTipoSolicitud(TipoSolicitud dtoTipoSolicitud) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarTipoSolicitud'");
    }

    @Override
    public void deleteTipoSolicitudes(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteTipoSolicitudes'");
    }

    @Override
    public TipoSolicitud updateTipoSolicitud(String id, TipoSolicitud dtoTipoSolicitud) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateTipoSolicitud'");
    }

}
