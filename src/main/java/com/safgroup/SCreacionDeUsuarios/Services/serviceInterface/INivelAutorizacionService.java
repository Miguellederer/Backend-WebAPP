package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.NivelAutorizacion;
import net.safgroup.java_controlls.services.ICommonService;

public interface INivelAutorizacionService extends ICommonService<NivelAutorizacion> {

    public List<NivelAutorizacion> listNivelAutorizacions();

    public Optional<NivelAutorizacion> buscarNivelAutorizacion(String id);

    public NivelAutorizacion guardNivelAutorizacion(NivelAutorizacion dtoNivelAutorizacion);

    public void deleteNivelAutorizacion(String id);

    public NivelAutorizacion updateNivelAutorizacion(String id, NivelAutorizacion dtoNivelAutorizacion);

}
