package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleNegocioAreaPaisRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudAreaRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudAreaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudArea;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SolicitudAreaService extends CommonService<SolicitudArea, ISolicitudAreaRepository>
        implements ISolicitudAreaService {


    private ISolicitudesRepository iSolicitudesRepository;
    private ISolicitudAreaRepository iSolicitudAreaRepository;
    private IRoleNegocioAreaPaisRepository iRoleNegocioAreaPaisRepository;
    private ModelMapper modelMapper;

    public SolicitudAreaService (ISolicitudesRepository iSolicitudesRepository, ISolicitudAreaRepository iSolicitudAreaRepository,
    IRoleNegocioAreaPaisRepository iRoleNegocioAreaPaisRepository, ModelMapper modelMapper ){
    this.iRoleNegocioAreaPaisRepository = iRoleNegocioAreaPaisRepository;
    this.iSolicitudAreaRepository = iSolicitudAreaRepository;
    this.iSolicitudesRepository = iSolicitudesRepository;
    this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public void solArea(dtoSolicitudArea dto) {
        Solicitudes solicitudes = iSolicitudesRepository.findById(dto.getSolicitudId()).orElse(null);

        if (solicitudes == null) {
            throw new IllegalArgumentException("La Solicitud que desea ingresar ya ha sido ingresada");

        }

        SolicitudArea solicitudArea = modelMapper.map(dto, SolicitudArea.class);
        iSolicitudAreaRepository.save(solicitudArea);

    }
    

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SolicitudArea> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolicitudArea> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public SolicitudArea save(SolicitudArea id) {
        return repo.save(id);
    }

    @Override
    public List<com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea> listSolicitudAreas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listSolicitudAreas'");
    }

    @Override
    public Optional<com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea> buscarSolicitudArea(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSolicitudArea'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea guardarSolicitudArea(
            com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea dtoSoliicSolicitudArea) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardarSolicitudArea'");
    }

    @Override
    public void SolicitudArea(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SolicitudArea'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea updatSolicitudArea(String id,
            com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea dtoSolicitudArea) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatSolicitudArea'");
    }

}
