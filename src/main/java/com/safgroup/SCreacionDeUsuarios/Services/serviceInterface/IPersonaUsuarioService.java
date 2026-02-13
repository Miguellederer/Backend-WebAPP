package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPersonaUsuario;
import net.safgroup.java_controlls.services.ICommonService;

public interface IPersonaUsuarioService extends ICommonService<Personas> {

    void CrearPersonaUsuario(dtoPersonaUsuario newPersonaUsuario);

    public List<Personas> listPersonas();

    public Optional<Personas> buscarActivos(String id);

    public Personas guardarpPersonas(Personas dtoPersonaUsuario);

    public void deletePersonas(String id);

    public Personas updatPersonas(String id, Personas dtoPersonaUsuario);

    public UsuariosPlataforma updateUsuario(String id, UsuariosPlataforma dtoPersonaUsuario);

}
