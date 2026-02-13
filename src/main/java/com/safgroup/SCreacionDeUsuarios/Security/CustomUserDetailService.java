package com.safgroup.SCreacionDeUsuarios.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUsuarioPlataformaRepository;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private IUsuarioPlataformaRepository iUsuarioPlataformaRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'loadUserByUsername'");
    }

    public UserDetails loadUserByIdAndValidateToken(String uid, String newToken) {
        // Recupera el usuario de la base de datos
        UserDetails user = iUsuarioPlataformaRepository.findById(uid)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        return user;

    }

}
