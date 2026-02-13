package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IAllRolesRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPermisosRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleAppRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IRoleAppService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesApp;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class RoleAppService extends CommonService<RolesApp, IRoleAppRepository> implements IRoleAppService {

    private IRoleAppRepository iRoleAppRepository;
    private ModelMapper modelMapper;
    private IAllRolesRepository iAllRolesRepository;
    private IPermisosRepository iPermisosRepository;

    public RoleAppService(IPermisosRepository iPermisosRepository, IAllRolesRepository iAllRolesRepository, ModelMapper modelMapper, IRoleAppRepository iRoleAppRepository) {
        this.iRoleAppRepository = iRoleAppRepository;
        this.modelMapper = modelMapper;
        this.iAllRolesRepository = iAllRolesRepository;
        this.iPermisosRepository = iPermisosRepository;
    }

    // Servicio para la obtencion de Roles y sus permisos
    public Optional<dtoGetRoles> getRolesById(String id) {
        Optional<RolesApp> rolesPermisos = iRoleAppRepository.findById(id);
        if (rolesPermisos.isEmpty()) {
            return Optional.empty();
        }

        RolesApp role = rolesPermisos.get();
        dtoGetRoles dtoRoles = modelMapper.map(role, dtoGetRoles.class);
        return Optional.of(dtoRoles);

    }

    //Metodo para llamar a todas entitys en formato DTO
    public List<dtoGetRoles> getAllRoles(){
        return iRoleAppRepository.findAllAsDTO();
    }



    @Override
    public Optional<RolesApp> buscarRolesApp(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarRolesApp'");
    }

    @Override
    public RolesApp guardRolesApp(RolesApp dtoRolesApp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardRolesApp'");
    }

    @Override
    public void deleteRolesApp(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteRolesApp'");
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolesApp> findAll() {
        return repo.findAll();
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<RolesApp> findById(String id) {
        Optional<RolesApp> rol = repo.findById(id);
        return rol;
    }

    @Override
    public dtoRolesApp updateRolebyId(String id, dtoRolesApp roleDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateRolebyId'");
    }

    @Override
    public List<RolesApp> listNRolesApps() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listNRolesApps'");
    }


}
