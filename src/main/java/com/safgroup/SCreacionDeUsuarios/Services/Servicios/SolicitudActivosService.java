package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IActivosRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudActivosRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudActivosService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudActivos;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SolicitudActivosService extends CommonService<SolicitudActivos, ISolicitudActivosRepository>
        implements ISolicitudActivosService {

    private ISolicitudActivosRepository iSolicitudActivosRepository;
    private IActivosRepository iActivosRepository;
    private ISolicitudesRepository iSolicitudesRepository;
    private ModelMapper modelMapper;

    public SolicitudActivosService(ModelMapper modelMapper, ISolicitudActivosRepository iSolicitudActivosRepository,
            IActivosRepository iActivosRepository,
            ISolicitudesRepository iSolicitudesRepository) {
        this.iActivosRepository = iActivosRepository;
        this.iSolicitudActivosRepository = iSolicitudActivosRepository;
        this.iSolicitudesRepository = iSolicitudesRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public void solActivo(dtoSolicitudActivos dto) {
        Solicitudes solicitudes = iSolicitudesRepository.findById(dto.getSolicitudId()).orElse(null);

        if (solicitudes == null) {
            throw new IllegalArgumentException("La Solicitud que desea ingresar ya ha sido ingresada");

        }

        SolicitudActivos solicitudActivos = modelMapper.map(dto, SolicitudActivos.class);
        iSolicitudActivosRepository.save(solicitudActivos);

    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SolicitudActivos> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolicitudActivos> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public SolicitudActivos save(SolicitudActivos id) {
        return repo.save(id);
    }

    @Override
    public List<Activos> listActivos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listActivos'");
    }

    @Override
    public Optional<com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos> buscarSolicitudActivos(
            String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSolicitudActivos'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos guardarSolicitudActivos(
            com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos dtoSolicitudActivos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarSolicitudActivos'");
    }

    @Override
    public void SolicitudActivos(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SolicitudActivos'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos updateSolicitudActivos(String id,
            com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos dtoSolicitudActivos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSolicitudActivos'");
    }

}
