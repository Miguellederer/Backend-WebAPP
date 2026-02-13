package com.safgroup.SCreacionDeUsuarios.Models.System;

/**
* @author Miguel Lederer
* @version 1.0
* 15/10/2024
* La clase Usuarios manejara los usuarios nuevos y los ingresados en el sistema
* */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.safgroup.SCreacionDeUsuarios.Class.SuperClass;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class UsuariosPlataforma extends SuperClass implements UserDetails {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_usuarios")
    private String id;

    @Column(name = "usuario")
    private String usuario;

    @Column(name = "password")
    private String password;

    // Al crear el nuevo usuario el valor predeterminado sera de true
    @Column(name = "estado")
    private boolean estado = true;

    @Column(name = "failslogin")
    private int failslogin;

    @ManyToMany
    @JoinTable(name = "usuario_plataforma", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "id_plataforma"))
    private List<Plataforma> plataformas = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "id_persona", referencedColumnName = "id_persona")
    private Personas persona;


    @ManyToOne
    @JoinColumn(name = "roleApp_id", referencedColumnName = "id_role_app")
    private RolesApp role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getUsername() {
        return usuario;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }


}
