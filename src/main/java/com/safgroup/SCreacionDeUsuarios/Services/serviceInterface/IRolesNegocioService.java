package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import net.safgroup.java_controlls.services.ICommonService;

public interface IRolesNegocioService extends ICommonService<RolesNegocio> {

    public List<RolesNegocio> listNRolesNegocios();

    public Optional<RolesNegocio> buscarRolesNegocio(String id);

    public RolesNegocio guardaRolesNegocio(RolesNegocio dtoRolesNegocio);

    public void deleteRolesNegocio(String id);

    public RolesNegocio updatRolesNegocio(String id, RolesNegocio dtRolesNegocio);

}
