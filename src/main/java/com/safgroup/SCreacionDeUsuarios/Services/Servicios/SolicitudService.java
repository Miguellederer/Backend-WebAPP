package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudes;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SolicitudService extends CommonService<Solicitudes, ISolicitudesRepository> implements ISolicitudService {

    private ISolicitudesRepository iSolicitudesRepository;
    private ModelMapper modelMapper;

    public SolicitudService(ISolicitudesRepository iSolicitudesRepository, ModelMapper modelMapper) {
        this.iSolicitudesRepository = iSolicitudesRepository;
        this.modelMapper = modelMapper;

    }

    @Override
    @Transactional
    public void crearSolicitud(dtoSolicitudes solicitud) {
        Solicitudes solicitudDB = iSolicitudesRepository.findById(solicitud.getId()).orElse(null);

        if (solicitudDB == null) {
            throw new IllegalArgumentException("La Solicitud que desea ingresar ya ha sido ingresada");
        }

        // agregar condicional para validar el usuario y su solicitud

        // solicitud.setId(UUID.randomUUID().toString());
        // solicitud.setFechaSolicitud(solicitud.getFechaSolicitud());
        // solicitud.setObservaciones(solicitud.getObservaciones());
        // solicitud.setUsuario(usu);
        // solicitud.setEstado(estados);
        // solicitud.setPais(pais);
        // solicitud.setTipo(tipo);
        Solicitudes solicitudesNew = modelMapper.map(solicitud, Solicitudes.class);
        iSolicitudesRepository.save(solicitudesNew);

    }

    @Override
    public List<Solicitudes> listTipoSolicitud() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listTipoSolicitud'");
    }

    @Override
    public Optional<Solicitudes> buscarTipoSolicitud(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarTipoSolicitud'");
    }

    @Override
    public Solicitudes guardarTipoSolicitud(Solicitudes dtoSolicitudes) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarTipoSolicitud'");
    }

    @Override
    public void deleteSolicitudes(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSolicitudes'");
    }

    @Override
    public Solicitudes updateSolicitudes(String id, Solicitudes Solicitudes) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSolicitudes'");
    }

}
