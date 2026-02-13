package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.TipoSolXRole;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoTipoSolxRole;
import net.safgroup.java_controlls.services.ICommonService;

public interface ITipoSolxRoleService extends ICommonService<TipoSolXRole> {

    public List<TipoSolXRole> listTipoUsuarioxRoles();

    public Optional<TipoSolXRole> buscarTipoUsuarioxRole(String id);

    public TipoSolXRole guardTipoUsuarioxRole(TipoSolXRole dtoTipoUsuarioxRole);

    public void deleteTipoUsuarioxRole(String id);

    public TipoSolXRole updTipoUsuarioxRole(String id, TipoSolXRole dTipoUsuarioxRole);

    void tipoSolxRole(dtoTipoSolxRole dto);

}
