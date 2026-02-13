package com.safgroup.SCreacionDeUsuarios.Services.Servicios;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUsuarioPlataformaRepository;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.Services.serviceInterface.IUsuarioService;
import net.safgroup.java_controlls.services.CommonService;

@Service
public class UsuarioService extends CommonService<UsuariosPlataforma, IUsuarioPlataformaRepository>
      implements IUsuarioService {

   @Override
   @Transactional(readOnly = false)
   public void deleteById(String id) {
      repo.deleteById(id);
   }

   @Override
   @Transactional(readOnly = true)
   public List<UsuariosPlataforma> findAll() {
      return repo.findAll();
   }

   // @Override
   // @Transactional(readOnly = true)
   // public Optional <UsuariosPlataforma> findUsuarioById (String id){
   // return repo.findUsuarioById(id);
   // }

   @Override
   @Transactional
   public UsuariosPlataforma save(UsuariosPlataforma id) {
      return repo.save(id);
   }

   @Override
   public List<UsuariosPlataforma> listUsuariosPlataformas() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'listUsuariosPlataformas'");
   }

   @Override
   public UsuariosPlataforma guardUsuariosPlataforma(UsuariosPlataforma dtoUsuariosPlataforma) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'guardUsuariosPlataforma'");
   }

   @Override
   public void deleteUsuarioPlataforma(String id) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'deleteUsuarioPlataforma'");
   }

   @Override
   public UsuariosPlataforma updateUsuariosPlataforma(String id, UsuariosPlataforma dtoUsuariosPlataforma) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'updateUsuariosPlataforma'");
   }

   public static void logoutUserIsTokenInvalid(String userIdFromJwtToken) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'logoutUserIsTokenInvalid'");
   }

   @Override
   public Optional<UsuariosPlataforma> buscarUsuarioPlataforma(String id) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'buscarUsuarioPlataforma'");
   }

   @Override
   public Optional<UsuariosPlataforma> findByUsuario(String usuario) {
      return repo.findByUsuario(usuario);
      // Metodo para devolver un objeto de la entidad UsuarioPlataforma
   }

   public Object findByIdusuario() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'findByIdusuario'");
   }

   @Override
   @Transactional
   public UsuariosPlataforma findByIdusuario(String id) {
      return repo.findUserById(id);

   }

}
