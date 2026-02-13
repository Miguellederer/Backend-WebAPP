package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionesUsuarios;
import net.safgroup.java_controlls.services.ICommonService;

public interface IOpcionesUsuarios extends ICommonService<OpcionesUsuarios> {

    public List<OpcionesUsuarios> listOpcionesUsuarios();

    public Optional<OpcionesUsuarios> buscarOpcionesUsuarios(String id);

    public OpcionesUsuarios guardOpcionesUsuarios(OpcionesUsuarios dtoOpcionesUsuarios);

    public void OpcionesUsuarios(String id);

    public OpcionesUsuarios updatOpcionesUsuarios(String id, OpcionesUsuarios dtOpcionesUsuarios);

}
