package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.EstadosSolicitud;
import net.safgroup.java_controlls.services.ICommonService;

public interface IEstadoSolicitudService extends ICommonService<EstadosSolicitud> {

    public List<EstadosSolicitud> listEstadoSolicitud();

    public Optional<EstadosSolicitud> buscarEstadosSolicitud(String id);

    public EstadosSolicitud guardarEstadosSolicitud(EstadosSolicitud dtoEstadosSolicitud);

    public void deleteEstadosSolicitud(String id);

    public EstadosSolicitud updateEstadosSolicitud(String id, EstadosSolicitud dtoEstadosSolicitud);

}
