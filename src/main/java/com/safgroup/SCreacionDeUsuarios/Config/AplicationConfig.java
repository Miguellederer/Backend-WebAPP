package com.safgroup.SCreacionDeUsuarios.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUserDetailsService;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.UsuarioService;
import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
@EnableJpaAuditing
public class AplicationConfig {

    private final UsuarioService uservice;

    @Bean
    IUserDetailsService userDetailsService() {
        return (uid, token) -> uservice.findByIdusuario(uid);
    }

    // @Bean
    // void userLogoutService(String uid) {
    // User user = uservice.findUserById(uid);
    // user.setIsOnline(false);
    // user.setActiveCompany(null);
    // uservice.save(user);
    // }

}
