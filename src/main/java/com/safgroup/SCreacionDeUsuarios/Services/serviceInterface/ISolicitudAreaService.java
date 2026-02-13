package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudArea;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudAreaService extends ICommonService<SolicitudArea> {

    public List<SolicitudArea> listSolicitudAreas();

    public Optional<SolicitudArea> buscarSolicitudArea(String id);

    public SolicitudArea guardarSolicitudArea(SolicitudArea dtoSoliicSolicitudArea);

    public void SolicitudArea(String id);

    public SolicitudArea updatSolicitudArea(String id, SolicitudArea dtoSolicitudArea);

    void solArea(dtoSolicitudArea dto);
}
