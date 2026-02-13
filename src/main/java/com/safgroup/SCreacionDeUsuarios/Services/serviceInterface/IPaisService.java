package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import net.safgroup.java_controlls.services.ICommonService;

public interface IPaisService extends ICommonService<Pais> {

    public List<Pais> listPais();

    public Optional<Pais> buscarPais(String id);

    public Pais guardarPais(Pais dtoPais);

    public void deletePais(String id);

    public Pais updatePais(String id, Pais dtoPais);

}
