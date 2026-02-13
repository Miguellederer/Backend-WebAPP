package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ISolicitudesRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudPlataforma;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ISolicitudPlataformaService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudPlataforma;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class SolicitudPlataformaService extends CommonService<SolicitudPlataforma, ISolicitudPlataformaRepository>
        implements ISolicitudPlataformaService {

    private ISolicitudPlataformaRepository iSolicitudPlataformaRepository;
    private IPlataformaRepository iPlataformaRepository;
    private ISolicitudesRepository iSolicitudesRepository;
    private ModelMapper modelMapper;

    public SolicitudPlataformaService(ISolicitudPlataformaRepository iSolicitudPlataformaRepository,
            IPlataformaRepository iPlataformaRepository,
            ISolicitudesRepository iSolicitudesRepository, ModelMapper modelMapper) {
        this.iPlataformaRepository = iPlataformaRepository;
        this.iSolicitudPlataformaRepository = iSolicitudPlataformaRepository;
        this.iSolicitudesRepository = iSolicitudesRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public void solPlataforma(dtoSolicitudPlataforma dto) {
        Solicitudes solicitudes = iSolicitudesRepository.findById(dto.getSolicitudId()).orElse(null);

        if (solicitudes == null) {
            throw new IllegalArgumentException("La Solicitud que desea ingresar ya ha sido ingresada");

        }

        SolicitudPlataforma solicitudPlataforma = modelMapper.map(dto, SolicitudPlataforma.class);
        iSolicitudPlataformaRepository.save(solicitudPlataforma);

    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SolicitudPlataforma> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolicitudPlataforma> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public SolicitudPlataforma save(SolicitudPlataforma id) {
        return repo.save(id);
    }

    @Override
    public List<SolicitudPlataforma> listSolicitudPlataformas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listSolicitudPlataformas'");
    }

    @Override
    public Optional<SolicitudPlataforma> buscarSolicitudPlataforma(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarSolicitudPlataforma'");
    }

    @Override
    public SolicitudPlataforma guardSolicitudPlataforma(SolicitudPlataforma dtoSolicitudPlataforma) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardSolicitudPlataforma'");
    }

    @Override
    public void deleteSolicitudPlataforma(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSolicitudPlataforma'");
    }

    @Override
    public SolicitudPlataforma updateSolicitudPlataforma(String id, SolicitudPlataforma dtoSolicitudPlataforma) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSolicitudPlataforma'");
    }

}
