package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ITipoSolicitudRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ITipoSolicitudService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class TIpoSolicitudService extends CommonService<TipoSolicitud, ITipoSolicitudRepository>
        implements ITipoSolicitudService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoSolicitud> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TipoSolicitud> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public TipoSolicitud save(TipoSolicitud id) {
        return repo.save(id);
    }

    @Override
    public List<TipoSolicitud> listTIpoSolicitud() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listTIpoSolicitud'");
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
    public void deleteTipoSolicitud(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteTipoSolicitud'");
    }

    @Override
    public TipoSolicitud updateTipoSolicitud(String id, TipoSolicitud dtoTipoSolicitud) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateTipoSolicitud'");
    }
}
