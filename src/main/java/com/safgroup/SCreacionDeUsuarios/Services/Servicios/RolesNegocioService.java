package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IRoleNegocioRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IRolesNegocioService;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocio;

import net.safgroup.java_controlls.services.CommonService;

@Service
public class RolesNegocioService extends CommonService<RolesNegocio, IRoleNegocioRepository>
        implements IRolesNegocioService {

    @Autowired
    private IRoleNegocioRepository iRoleNegocioRepository;

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolesNegocio> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RolesNegocio> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public RolesNegocio save(RolesNegocio id) {
        return repo.save(id);
    }

    @Override
    public List<RolesNegocio> listNRolesNegocios() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listNRolesNegocios'");
    }

    @Override
    public Optional<RolesNegocio> buscarRolesNegocio(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarRolesNegocio'");
    }

    @Override
    public RolesNegocio guardaRolesNegocio(RolesNegocio dtoRolesNegocio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardaRolesNegocio'");
    }

    @Override
    public void deleteRolesNegocio(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteRolesNegocio'");
    }

    @Override
    public RolesNegocio updatRolesNegocio(String id, RolesNegocio dtRolesNegocio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatRolesNegocio'");
    }

      //Metodo para llamar a todas entitys en formato DTO
    public List<dtoRolesNegocio> getAllRoles(){
        return iRoleNegocioRepository.findAllAsDTO();
    }


}
