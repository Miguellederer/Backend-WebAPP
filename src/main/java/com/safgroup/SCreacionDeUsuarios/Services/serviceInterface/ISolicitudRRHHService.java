package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudRRHH;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudRRHHService extends ICommonService<SolicitudRRHH> {

    public List<SolicitudRRHH> listSolicitudRRHH();

    public Optional<SolicitudRRHH> buscarSolicitudRRHH(String id);

    public SolicitudRRHH guardarSolicitudRRHH(SolicitudRRHH dtoSolicitudRRHH);

    public void deleteSolicitudRRHH(String id);

    public SolicitudRRHH updateSolicitudRRHH(String id, SolicitudRRHH SolicitudRRHH);

}
