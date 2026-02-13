package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import net.safgroup.java_controlls.services.ICommonService;

public interface IPermisosService extends ICommonService<Permisos> {

    public List<Permisos> listPermisos();

    public Optional<Permisos> buscarPermisos(String id);

    public Permisos guardarPermiso(Permisos dtoPermisos);

    public void deletePermiso(String id);

    public Permisos updatePermisos(String id, Permisos dtoPermisos);

}
