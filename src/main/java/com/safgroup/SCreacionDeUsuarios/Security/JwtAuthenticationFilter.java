package com.safgroup.SCreacionDeUsuarios.Security;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import com.safgroup.SCreacionDeUsuarios.Interfaces.IUserDetailsService;
import com.safgroup.SCreacionDeUsuarios.Services.Servicios.UsuarioService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@Component
@Order(2)
@AllArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtSecurity jwtService;

	@Autowired
	private IUserDetailsService detailsService;

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull FilterChain filterChain)
			throws ServletException, IOException {
		final String token = getTokenFromRequest(request);

		if (token == null) {
			filterChain.doFilter(request, response);
			return;
		}
		if (jwtService.validate(token)) {
			String uid = jwtService.getUsernameFromJwtToken(token);
			if (uid != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				String newToken = "Bearer " + token;
				UserDetails userDetails = detailsService.loadUserByIdAndValidateToken(uid, newToken);
				if (userDetails != null) {
					UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());
					authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authtoken);
					filterChain.doFilter(request, response);
					return;
				}
			}
		}
		UsuarioService.logoutUserIsTokenInvalid(jwtService.getUserIdFromJwtToken(token));
		SecurityContextHolder.clearContext();
		filterChain.doFilter(request, response);
	}

	private String getTokenFromRequest(HttpServletRequest request) {
		final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

		if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
			return authHeader.substring(7);
		}
		return null;
	}
}
