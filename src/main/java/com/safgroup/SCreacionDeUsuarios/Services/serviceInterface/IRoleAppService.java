package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesApp;
import net.safgroup.java_controlls.services.ICommonService;

public interface IRoleAppService extends ICommonService<RolesApp> {

    public List<RolesApp> listNRolesApps();

    public Optional<RolesApp> buscarRolesApp (String id);


    public RolesApp guardRolesApp (RolesApp dtoRolesApp);
 

    public void deleteRolesApp(String id);
 
    
    public dtoRolesApp updateRolebyId (String id, dtoRolesApp roleDto);

    public Optional <dtoGetRoles> getRolesById(String id);




}
