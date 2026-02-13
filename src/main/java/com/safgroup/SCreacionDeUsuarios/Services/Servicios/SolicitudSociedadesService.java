package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISociedadesRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudSociedadesRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudSociedades;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudSociedadesService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudSociedades;
import net.safgroup.java_controlls.services.CommonService;

@Service

public class SolicitudSociedadesService extends CommonService<SolicitudSociedades, ISolicitudSociedadesRepository>
        implements ISolicitudSociedadesService {

    private ISolicitudSociedadesRepository iSolicitudSociedadesRepository;
    private ModelMapper modelMapper;
    private ISociedadesRepository isociedadesRepository;
    private ISolicitudesRepository iSolicitudesRepository;

    public SolicitudSociedadesService(
            ISolicitudSociedadesRepository iSolicitudSociedadesRepository, ISociedadesRepository iSociedadesRepository,
            ISolicitudesRepository iSolicitudesRepository) {
        this.iSolicitudSociedadesRepository = iSolicitudSociedadesRepository;
    }

    @Override
    @Transactional
    public SolicitudSociedades asignarSociedades(dtoSolicitudSociedades dto) {
        Sociedades sociedades = isociedadesRepository.findById(dto.getSociedadesId()).orElseThrow();
        Solicitudes solicitudes = iSolicitudesRepository.findById(dto.getSolicitudId()).orElseThrow();

        SolicitudSociedades sSolicitudSociedades = new SolicitudSociedades();
        sSolicitudSociedades.setSociedades(sociedades);
        sSolicitudSociedades.setSolicitudes(solicitudes);
        return iSolicitudSociedadesRepository.save(sSolicitudSociedades);

    }

    @Override
    public List<SolicitudSociedades> listSolicitudSociedades() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listSolicitudSociedades'");
    }

    @Override
    public Optional<SolicitudSociedades> buscarSolicitudesSociedades(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSolicitudesSociedades'");
    }

    @Override
    public SolicitudSociedades guardarSolicitudSociedades(SolicitudSociedades dtoSolicitudSociedades) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarSolicitudSociedades'");
    }

    @Override
    public void deleteSolicitudSociedades(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSolicitudSociedades'");
    }

    @Override
    public SolicitudSociedades upSolicitudSociedades(String id, SolicitudSociedades dtoSolicitudSociedades) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'upSolicitudSociedades'");
    }

}
