package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.EtapaAutorizacion;
import net.safgroup.java_controlls.services.ICommonService;

public interface IEtapaAutorizacionService extends ICommonService<EtapaAutorizacion> {

    public List<EtapaAutorizacion> listEtapaAutorizacion();

    public Optional<EtapaAutorizacion> buscarEtapaAutorizacion(String id);

    public EtapaAutorizacion guardarEtapaAutorizacion(EtapaAutorizacion dtoEtapaAutorizacion);

    public void deleteEtapaAutorizacion(String id);

    public EtapaAutorizacion updateEtapaAutorizacion(String id, EtapaAutorizacion dtoEtapaAutorizacion);

}
