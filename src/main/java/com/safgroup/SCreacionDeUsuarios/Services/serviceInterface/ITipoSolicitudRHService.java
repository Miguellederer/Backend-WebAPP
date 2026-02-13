package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.TipoSolicitudRRHH;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.TipoSolicitud;
import net.safgroup.java_controlls.services.ICommonService;

public interface ITipoSolicitudRHService extends ICommonService<TipoSolicitudRRHH> {

    public List<TipoSolicitud> listTipoSolicitud();

    public Optional<TipoSolicitud> buscarTipoSolicitud(String id);

    public TipoSolicitud guardarTipoSolicitud(TipoSolicitud dtoTipoSolicitud);

    public void deleteTipoSolicitudes(String id);

    public TipoSolicitud updateTipoSolicitud(String id, TipoSolicitud dtoTipoSolicitud);

}
