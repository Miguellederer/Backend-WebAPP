package com.safgroup.SCreacionDeUsuarios.Security;

import java.util.Arrays;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.client.endpoint.DefaultAuthorizationCodeTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequest;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        @Value("${config.app.cors}")
        private String cors;

        @Value("${upload.dir}")
        private String staticResources;

        private final JwtAuthenticationFilter jwtAuthenticationFilter;

        @Bean
        public BCryptPasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
                return http.getSharedObject(AuthenticationManagerBuilder.class).build();
        }

        @Bean
                public CorsConfigurationSource corsConfigurationSource() {
                        CorsConfiguration configuration = new CorsConfiguration();
                        configuration.setAllowedOrigins(Arrays.asList(cors));
                        configuration.addAllowedOrigin("http://localhost:4300/");
                        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
                        configuration.setAllowCredentials(true);
                        configuration.setAllowedHeaders(Arrays.asList("*"));
                        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
                        source.registerCorsConfiguration("/**", configuration);
                        return source;
                }

        @Bean
        SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                return http.cors(customizer -> customizer.configurationSource(corsConfigurationSource()))
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers(
                                                                // new RegexRequestMatcher("/swagger-ui.html", null),
                                                                // new RegexRequestMatcher("/swagger-ui/.*", null),
                                                                // new RegexRequestMatcher("/api-docs", null),
                                                                // new RegexRequestMatcher("/api-docs/.*", null),
                                                                // new RegexRequestMatcher("/api/v1/test/.*", null),
                                                                // new RegexRequestMatcher("/resources/.*", null),
                                                                // new RegexRequestMatcher("/api/v1/resources/.*",
                                                                // null),
                                                                new RegexRequestMatcher("/api/v1/Auth/.*", null),
                                                                new RegexRequestMatcher("/login", null),
                                                                // new RegexRequestMatcher("api/v1/persona/NewPersona",
                                                                // null),
                                                                // new RegexRequestMatcher("/api/v1/.*", null),
                                                                new RegexRequestMatcher("/error", null))
                                                .permitAll()
                                                .anyRequest().authenticated())
                                .oauth2Login(oauth2 -> oauth2
                                                .tokenEndpoint(token -> token
                                                                .accessTokenResponseClient(accessTokenResponseClient()))
                                                .defaultSuccessUrl("/home", true)
                                                .failureUrl("/login?error=true"))

                                .sessionManagement(sManager -> sManager
                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                                // .authenticationProvider(authProvider)
                                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                                .build();
        }

        private OAuth2AccessTokenResponseClient<OAuth2AuthorizationCodeGrantRequest> accessTokenResponseClient() {
                return new DefaultAuthorizationCodeTokenResponseClient();
        }
}
