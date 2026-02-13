package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudActivos;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudActivosService extends ICommonService<SolicitudActivos> {

    public List<Activos> listActivos();

    public Optional<SolicitudActivos> buscarSolicitudActivos(String id);

    public SolicitudActivos guardarSolicitudActivos(SolicitudActivos dtoSolicitudActivos);

    public void SolicitudActivos(String id);

    public SolicitudActivos updateSolicitudActivos(String id, SolicitudActivos dtoSolicitudActivos);

    void solActivo(dtoSolicitudActivos dto);

}
