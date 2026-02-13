package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IOpcionUsuarioRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IOpcionesRoleRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleAppRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionRole;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IOpcionRole;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoOpcionRole;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class OpcionRoleService extends CommonService<OpcionRole, IOpcionesRoleRepository> implements IOpcionRole {

   
    private IOpcionesRoleRepository iOpcionesRoleRepository;
    private IRoleAppRepository iRoleAppRepository;
    private IOpcionUsuarioRepository iOpcionUsuarioRepository;
    private ModelMapper modelMapper;

    public OpcionRoleService (IOpcionesRoleRepository iOpcionesRoleRepository,IRoleAppRepository iRoleAppRepository, IOpcionUsuarioRepository iOpcionUsuarioRepository,
    ModelMapper modelMapper ){
    this.iOpcionesRoleRepository = iOpcionesRoleRepository;
    this.iOpcionUsuarioRepository = iOpcionUsuarioRepository;
    this.iRoleAppRepository = iRoleAppRepository;
    this.modelMapper =  modelMapper;
    }
    

    @Override
    @Transactional
    public void opcionXRole(dtoOpcionRole dto) {
        RolesApp roles = iRoleAppRepository.findById(dto.getId()).orElse(null);
        OpcionesUsuarios opcion = iOpcionUsuarioRepository.findById(dto.getId()).orElse(null);

        if (roles == null || opcion == null) {
            throw new IllegalArgumentException("Role u Opciones no existen");
        }

        OpcionRole opciones = modelMapper.map(dto, OpcionRole.class);
        iOpcionesRoleRepository.save(opciones);

    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OpcionRole> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OpcionRole> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public OpcionRole save(OpcionRole id) {
        return repo.save(id);
    }

    @Override
    public List<OpcionRole> listOpcionRoles() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listOpcionRoles'");
    }

    @Override
    public Optional<OpcionRole> buscarOpcionRoles(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarOpcionRoles'");
    }

    @Override
    public OpcionRole guardOpcionRole(OpcionRole dtoOpcionRole) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardOpcionRole'");
    }

    @Override
    public void deleteOpcionRole(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteOpcionRole'");
    }

    @Override
    public OpcionRole updateOpcionRole(String id, OpcionRole dtoOpcionRole) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateOpcionRole'");
    }

}
