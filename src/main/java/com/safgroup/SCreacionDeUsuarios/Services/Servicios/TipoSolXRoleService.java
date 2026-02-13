package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.ITipoSolXRoleRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.TipoSolXRole;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.ITipoSolxRoleService;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoTipoSolxRole;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class TipoSolXRoleService extends CommonService<TipoSolXRole, ITipoSolXRoleRepository>
        implements ITipoSolxRoleService {

    private ITipoSolXRoleRepository iTipoSolXRoleRepository;
    private ModelMapper modelMapper;

    public TipoSolXRoleService(ModelMapper modelMapper, ITipoSolXRoleRepository iTipoSolXRoleRepository) {
        this.iTipoSolXRoleRepository = iTipoSolXRoleRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public void tipoSolxRole(dtoTipoSolxRole dto) {

        TipoSolXRole tipo = modelMapper.map(dto, TipoSolXRole.class);
        iTipoSolXRoleRepository.save(tipo);
    }

    @Override
    public List<TipoSolXRole> listTipoUsuarioxRoles() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listTipoUsuarioxRoles'");
    }

    @Override
    public Optional<TipoSolXRole> buscarTipoUsuarioxRole(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarTipoUsuarioxRole'");
    }

    @Override
    public TipoSolXRole guardTipoUsuarioxRole(TipoSolXRole dtoTipoUsuarioxRole) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardTipoUsuarioxRole'");
    }

    @Override
    public void deleteTipoUsuarioxRole(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteTipoUsuarioxRole'");
    }

    @Override
    public TipoSolXRole updTipoUsuarioxRole(String id, TipoSolXRole dTipoUsuarioxRole) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updTipoUsuarioxRole'");
    }

}
