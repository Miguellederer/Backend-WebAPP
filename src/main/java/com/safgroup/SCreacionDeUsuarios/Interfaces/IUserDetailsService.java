package com.safgroup.SCreacionDeUsuarios.Interfaces;

import org.springframework.security.core.userdetails.UserDetails;

public interface IUserDetailsService {

    UserDetails loadUserByIdAndValidateToken(String id, String token);
}
