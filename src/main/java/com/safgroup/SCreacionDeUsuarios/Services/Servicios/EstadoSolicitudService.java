package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IEstadosSolicitudRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.EstadosSolicitud;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IEstadoSolicitudService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class EstadoSolicitudService extends CommonService<EstadosSolicitud, IEstadosSolicitudRepository>
        implements IEstadoSolicitudService {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadosSolicitud> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EstadosSolicitud> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public EstadosSolicitud save(EstadosSolicitud id) {
        return repo.save(id);
    }

    @Override
    public List<EstadosSolicitud> listEstadoSolicitud() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listEstadoSolicitud'");
    }

    @Override
    public Optional<EstadosSolicitud> buscarEstadosSolicitud(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarEstadosSolicitud'");
    }

    @Override
    public EstadosSolicitud guardarEstadosSolicitud(EstadosSolicitud dtoEstadosSolicitud) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarEstadosSolicitud'");
    }

    @Override
    public void deleteEstadosSolicitud(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteEstadosSolicitud'");
    }

    @Override
    public EstadosSolicitud updateEstadosSolicitud(String id, EstadosSolicitud dtoEstadosSolicitud) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateEstadosSolicitud'");
    }
}
