package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import net.safgroup.java_controlls.services.ICommonService;

public interface IPlataformaService extends ICommonService<Plataforma> {

    public List<Plataforma> listPlataformas();

    public Optional<Plataforma> buscarPlataforma(String id);

    public Plataforma guardarPlataforma(Plataforma dtoPlataforma);

    public void deletePlataforma(String id);

    public Plataforma updatePlataforma(String id, Plataforma dtoPlataforma);

}
