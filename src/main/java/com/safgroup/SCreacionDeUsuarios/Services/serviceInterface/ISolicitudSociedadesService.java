package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudSociedades;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudSociedades;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudSociedadesService extends ICommonService<SolicitudSociedades> {

    public List<SolicitudSociedades> listSolicitudSociedades();

    public Optional<SolicitudSociedades> buscarSolicitudesSociedades(String id);

    public SolicitudSociedades guardarSolicitudSociedades(SolicitudSociedades dtoSolicitudSociedades);

    public void deleteSolicitudSociedades(String id);

    public SolicitudSociedades upSolicitudSociedades(String id, SolicitudSociedades dtoSolicitudSociedades);

    SolicitudSociedades asignarSociedades(dtoSolicitudSociedades dto);

}
