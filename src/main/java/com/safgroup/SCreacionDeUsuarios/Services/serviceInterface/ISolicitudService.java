package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudes;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISolicitudService extends ICommonService<Solicitudes> {

    public List<Solicitudes> listTipoSolicitud();

    public Optional<Solicitudes> buscarTipoSolicitud(String id);

    public Solicitudes guardarTipoSolicitud(Solicitudes dtoSolicitudes);

    public void deleteSolicitudes(String id);

    public Solicitudes updateSolicitudes(String id, Solicitudes Solicitudes);

    void crearSolicitud(dtoSolicitudes newSolicitudes);

}
