package com.safgroup.SCreacionDeUsuarios.Services.serviceInterface;

import java.util.List;
import java.util.Optional;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import net.safgroup.java_controlls.services.ICommonService;

public interface IUsuarioService extends ICommonService<UsuariosPlataforma> {

    public List<UsuariosPlataforma> listUsuariosPlataformas();

    public Optional<UsuariosPlataforma> buscarUsuarioPlataforma(String id);

    public UsuariosPlataforma guardUsuariosPlataforma(UsuariosPlataforma dtoUsuariosPlataforma);

    public void deleteUsuarioPlataforma(String id);

    public UsuariosPlataforma updateUsuariosPlataforma(String id, UsuariosPlataforma dtoUsuariosPlataforma);

    Optional<UsuariosPlataforma> findByUsuario(String UsuariosPlataforma);

    public UsuariosPlataforma findByIdusuario(String id);

}
