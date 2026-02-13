package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocioAreaPais;
import net.safgroup.java_controlls.services.ICommonService;

public interface IRoleNegocioAreaPais extends ICommonService<RoleNegocioAreaPais> {

    public List<RoleNegocioAreaPais> listRoleNegocioAreaPais();

    public Optional<RoleNegocioAreaPais> buscarRoleNegocioAreaPais(String id);

    public RoleNegocioAreaPais guardRoleNegocioAreaPais(RoleNegocioAreaPais dtoRoleNegocioAreaPais);

    public void deleteRoleNegocioAreaPais(String id);

    public RoleNegocioAreaPais updatRoleNegocioAreaPais(String id, RoleNegocioAreaPais dtRoleNegocioAreaPais);

    void rolNegocio(dtoRolesNegocioAreaPais dto);

}
