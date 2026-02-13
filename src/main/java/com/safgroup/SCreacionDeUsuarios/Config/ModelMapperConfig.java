package com.safgroup.SCreacionDeUsuarios.Config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudActivos;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudArea;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudPlataforma;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.SolicitudSociedades;
import com.safgroup.SCreacionDeUsuarios.Models.Bitacoras.Solicitudes;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Area;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.EtapaAutorizacion;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Pais;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Plataforma;
import com.safgroup.SCreacionDeUsuarios.Models.Catalogos.Sociedades;
import com.safgroup.SCreacionDeUsuarios.Models.System.Menus;
import com.safgroup.SCreacionDeUsuarios.Models.System.OpcionRole;
import com.safgroup.SCreacionDeUsuarios.Models.System.Permisos;
import com.safgroup.SCreacionDeUsuarios.Models.System.Personas;
import com.safgroup.SCreacionDeUsuarios.Models.System.RoleNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesApp;
import com.safgroup.SCreacionDeUsuarios.Models.System.RolesNegocio;
import com.safgroup.SCreacionDeUsuarios.Models.System.TipoSolXRole;
import com.safgroup.SCreacionDeUsuarios.Models.System.UsuariosPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.Others.AuthUserDto;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoFindPersona;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoFindUser;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoGetRoles;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoMenuPadre;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoMenusPermisos;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPermisosRespuesta;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoPersonaUsuario;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoRespuestaPersona;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoRolesAppRespuesta;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudActivos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudArea;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudSociedades;
import com.safgroup.SCreacionDeUsuarios.dto.dtoBitacoras.dtoSolicitudes;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoArea;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoEtapaAutorizacion;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPais;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoPlataforma;
import com.safgroup.SCreacionDeUsuarios.dto.dtoCatalogos.dtoSociedades;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoMenus;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoOpcionRole;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoPermisos;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoPersonas;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesApp;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocio;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoRolesNegocioAreaPais;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoTipoSolxRole;
import com.safgroup.SCreacionDeUsuarios.dto.dtoSystem.dtoUsuarios;

@Configuration
public class ModelMapperConfig {

    @Bean
    ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setAmbiguityIgnored(true);
        modelMapper.getConfiguration().setFullTypeMatchingRequired(true);
        modelMapper.getConfiguration().setImplicitMappingEnabled(true);
        modelMapper.getConfiguration().setFieldMatchingEnabled(true);
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        modelMapper.typeMap(Solicitudes.class, dtoSolicitudes.class); // mapeo de la clase
        modelMapper.typeMap(dtoSolicitudes.class, Solicitudes.class);
        modelMapper.typeMap(UsuariosPlataforma.class, dtoFindUser.class);
        modelMapper.typeMap(Personas.class, dtoFindPersona.class);
        modelMapper.typeMap(Solicitudes.class, dtoSolicitudes.class);
        modelMapper.typeMap(RolesApp.class, dtoRolesApp.class);
        modelMapper.typeMap(RolesNegocio.class, dtoRolesNegocio.class);
        modelMapper.typeMap(Area.class, dtoArea.class);
        modelMapper.typeMap(Pais.class, dtoPais.class);
        modelMapper.typeMap(Plataforma.class, dtoPlataforma.class);
        modelMapper.typeMap(Sociedades.class, dtoSociedades.class);
        modelMapper.typeMap(EtapaAutorizacion.class, dtoEtapaAutorizacion.class);
        modelMapper.typeMap(UsuariosPlataforma.class, dtoUsuarios.class);
        modelMapper.typeMap(SolicitudSociedades.class, dtoSolicitudSociedades.class);
        modelMapper.typeMap(dtoSolicitudSociedades.class, SolicitudSociedades.class);
        modelMapper.typeMap(SolicitudActivos.class, dtoSolicitudActivos.class);
        modelMapper.typeMap(dtoSolicitudActivos.class, SolicitudActivos.class);
        modelMapper.typeMap(SolicitudPlataforma.class, dtoSolicitudPlataforma.class);
        modelMapper.typeMap(dtoSolicitudPlataforma.class, SolicitudPlataforma.class);
        modelMapper.typeMap(RoleNegocioAreaPais.class, dtoRolesNegocioAreaPais.class);
        modelMapper.typeMap(RolesApp.class, dtoRolesApp.class);
        modelMapper.typeMap(dtoRolesApp.class, dtoRolesAppRespuesta.class);
        modelMapper.typeMap(RolesApp.class, dtoGetRoles.class);
        modelMapper.typeMap(SolicitudArea.class, dtoSolicitudArea.class);
        modelMapper.typeMap(TipoSolXRole.class, dtoTipoSolxRole.class);
        modelMapper.typeMap(OpcionRole.class, dtoOpcionRole.class);
        modelMapper.typeMap(Personas.class, dtoPersonaUsuario.class);
        modelMapper.typeMap(Personas.class, dtoPersonas.class);
        modelMapper.typeMap(Menus.class, dtoMenus.class);
        modelMapper.typeMap(dtoMenus.class, dtoPermisosRespuesta.class);
        modelMapper.typeMap(Menus.class, dtoMenuPadre.class);
        modelMapper.typeMap(Permisos.class, dtoPermisos.class);
        modelMapper.typeMap(Permisos.class, dtoPermisosRespuesta.class);
        modelMapper.typeMap(UsuariosPlataforma.class, AuthUserDto.class);
        modelMapper.typeMap(UsuariosPlataforma.class, dtoPersonaUsuario.class);
        // modelMapper.typeMap(dtoRespuesta.class, dtoMenusPermisos.class);
        modelMapper.typeMap(UsuariosPlataforma.class, AuthUserDto.class);
        modelMapper.typeMap(Permisos.class, dtoMenusPermisos.class).addMappings(mapper -> {
            mapper.map(src -> src.getMenus().getId(), dtoMenusPermisos::setId);
            mapper.map(src -> src.getMenus().getMenuPadreId(), dtoMenusPermisos::setMenuPadreId);
            mapper.map(src -> src.getMenus().getName(), dtoMenusPermisos::setName);
            mapper.map(src -> src.getMenus().getOrden(), dtoMenusPermisos::setOrden);
            mapper.map(src -> src.getMenus().getRuta(), dtoMenusPermisos::setRuta);
        });
        modelMapper.typeMap(Permisos.class, dtoPermisosRespuesta.class).addMappings(mapper -> {
            mapper.map(src -> src.getMenus().getName(), dtoPermisosRespuesta::setNombreMenu);
        });
        modelMapper.typeMap(Personas.class, dtoRespuestaPersona.class).addMappings(mapper -> {
            mapper.map(src -> src.getUsuario().getUsername(), dtoRespuestaPersona::setUsuario);
            mapper.map(src -> src.getPais().getNombrePais(), dtoRespuestaPersona::setPais);
            mapper.map(src -> src.getPuesto().getNombreRole(), dtoRespuestaPersona::setPuesto);
            mapper.map(src -> src.getUsuario().getRole().getNombreRole(), dtoRespuestaPersona::setRole);

        });

        return modelMapper;

    }
}
