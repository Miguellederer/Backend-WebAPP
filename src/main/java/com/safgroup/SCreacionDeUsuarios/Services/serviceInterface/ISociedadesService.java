package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import net.safgroup.java_controlls.services.ICommonService;

public interface ISociedadesService extends ICommonService<Sociedades> {

    public List<Sociedades> listSociedades();

    public Optional<Sociedades> buscarSociedades(String id);

    public Sociedades guardarSociedades(Sociedades dtoSociedades);

    public void deleteSociedades(String id);

    public Sociedades updateSociedades(String id, Sociedades dtSociedades);

}
