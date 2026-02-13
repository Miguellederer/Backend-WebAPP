package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IOpcionUsuarioRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IOpcionesUsuarios;
import net.safgroup.java_controlls.services.CommonService;


@Service
public class OpcionesUsuariosService extends CommonService<OpcionesUsuarios, IOpcionUsuarioRepository>
        implements IOpcionesUsuarios {

    @Override
    @Transactional(readOnly = false)
    public void deleteById(String id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OpcionesUsuarios> findAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OpcionesUsuarios> findById(String id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public OpcionesUsuarios save(OpcionesUsuarios id) {
        return repo.save(id);
    }

    @Override
    public List<com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios> listOpcionesUsuarios() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listOpcionesUsuarios'");
    }

    @Override
    public Optional<com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios> buscarOpcionesUsuarios(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarOpcionesUsuarios'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios guardOpcionesUsuarios(
            com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios dtoOpcionesUsuarios) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'guardOpcionesUsuarios'");
    }

    @Override
    public void OpcionesUsuarios(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'OpcionesUsuarios'");
    }

    @Override
    public com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios updatOpcionesUsuarios(String id,
            com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios dtOpcionesUsuarios) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatOpcionesUsuarios'");
    }
}
