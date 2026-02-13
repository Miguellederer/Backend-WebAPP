package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudPlataforma;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudPlataformaService extends ICommonService<SolicitudPlataforma> {

    public List<SolicitudPlataforma> listSolicitudPlataformas();

    public Optional<SolicitudPlataforma> buscarSolicitudPlataforma(String id);

    public SolicitudPlataforma guardSolicitudPlataforma(SolicitudPlataforma dtoSolicitudPlataforma);

    public void deleteSolicitudPlataforma(String id);

    public SolicitudPlataforma updateSolicitudPlataforma(String id, SolicitudPlataforma dtoSolicitudPlataforma);

    void solPlataforma(dtoSolicitudPlataforma dto);

}
