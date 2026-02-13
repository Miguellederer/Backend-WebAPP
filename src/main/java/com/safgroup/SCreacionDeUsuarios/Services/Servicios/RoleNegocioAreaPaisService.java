package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IAreaRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IPaisRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleNegocioAreaPaisRepository;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleNegocioRepository;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IRoleNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocioAreaPais;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class RoleNegocioAreaPaisService extends CommonService<RoleNegocioAreaPais, IRoleNegocioAreaPaisRepository>
        implements IRoleNegocioAreaPais {

    private IAreaRepository iAreaRepository;
    private IPaisRepository iPaisRepository;
    private IRoleNegocioRepository iRoleNegocioRepository;

    public RoleNegocioAreaPaisService(IAreaRepository iAreaRepository, IPaisRepository iPaisRepository,
            IRoleNegocioRepository iRoleNegocioRepository) {
        this.iAreaRepository = iAreaRepository;
        this.iPaisRepository = iPaisRepository;
        this.iRoleNegocioRepository = iRoleNegocioRepository;
    }

    @Override
    @Transactional
    public void rolNegocio(dtoRolesNegocioAreaPais dto) {
        Area area = iAreaRepository.findById(dto.getAreaId()).orElse(null);
        Pais pais = iPaisRepository.findById(dto.getPaisId()).orElse(null);
        RolesNegocio puesto = iRoleNegocioRepository.findById(dto.getPuestoId()).orElse(null);

        RoleNegocioAreaPais rolNegocio = new RoleNegocioAreaPais();
        rolNegocio.setArea(area);
        rolNegocio.setPais(pais);
        rolNegocio.setRolesNegocio(puesto);
    }

    @Override
    public List<RoleNegocioAreaPais> listRoleNegocioAreaPais() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listRoleNegocioAreaPais'");
    }

    @Override
    public Optional<RoleNegocioAreaPais> buscarRoleNegocioAreaPais(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarRoleNegocioAreaPais'");
    }

    @Override
    public RoleNegocioAreaPais guardRoleNegocioAreaPais(RoleNegocioAreaPais dtoRoleNegocioAreaPais) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardRoleNegocioAreaPais'");
    }

    @Override
    public void deleteRoleNegocioAreaPais(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteRoleNegocioAreaPais'");
    }

    @Override
    public RoleNegocioAreaPais updatRoleNegocioAreaPais(String id, RoleNegocioAreaPais dtRoleNegocioAreaPais) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatRoleNegocioAreaPais'");
    }

}
