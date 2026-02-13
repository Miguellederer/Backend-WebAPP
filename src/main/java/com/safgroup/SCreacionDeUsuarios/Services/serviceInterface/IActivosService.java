package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Activos;
import net.safgroup.java_controlls.services.ICommonService;

public interface IActivosService extends ICommonService<Activos> {

    public List<Activos> listActivos();

    public Optional<Activos> buscarActivos(String id);

    public Activos guardarActivos(Activos dtoActivos);

    public void deleteActivos(String id);

    public Activos updateActivos(String id, Activos dtoActivos);

}
