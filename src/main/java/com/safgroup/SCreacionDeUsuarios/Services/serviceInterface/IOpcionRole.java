package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionRole;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoOpcionRole;
import net.safgroup.java_controlls.services.ICommonService;

public interface IOpcionRole extends ICommonService<OpcionRole> {

    public List<OpcionRole> listOpcionRoles();

    public Optional<OpcionRole> buscarOpcionRoles(String id);

    public OpcionRole guardOpcionRole(OpcionRole dtoOpcionRole);

    public void deleteOpcionRole(String id);

    public OpcionRole updateOpcionRole(String id, OpcionRole dtoOpcionRole);

    void opcionXRole(dtoOpcionRole dto);
}
