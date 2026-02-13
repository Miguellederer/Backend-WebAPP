package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import net.safgroup.java_controlls.services.ICommonService;

public interface IPersonaService extends ICommonService<Personas> {

    public List<Personas> listPersonas();

    public Optional<Personas> buscarPersonas(String id);

    public Personas guardarPersonas(Personas dtoPersonas);

    public void deletePersonas(String id);

    public Personas updatePersonas(String id, Personas dtPersonas);

}
