package com.spring_boot_gimnasio.configuration.security;

import com.spring_boot_gimnasio.configuration.security.handler.CustomAccessDeniedHandler;
import com.spring_boot_gimnasio.configuration.security.handler.CustomAuthenticationEntryPoint;
import com.spring_boot_gimnasio.persistence.enums.RolEnum;
import com.spring_boot_gimnasio.util.jwt.filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
// activa la configuracion de seguridad web de spring security (filtros, autenticacion, autorizacion,etc)
@EnableMethodSecurity// permite la seguridad a nivel de metodos (anotaciones como @PreAuthorize, @Secured, etc.)
public class SecurityConfig {

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private CustomAccessDeniedHandler accessDeniedHandler;

    @Autowired
    private CustomAuthenticationEntryPoint authenticationEntryPoint;

    // Define la cadena de filtros de seguridad que se aplicará a todas las solicitudes HTTP.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .cors(Customizer.withDefaults()) // permite solicitudes desde otros dominios ej cors de spring security
                .csrf(csrf -> csrf.disable()) // se usa JWT para la autenticación y no usamos sesiones
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))// no cree ni use sesiones HTTP, cada request debe llevar TOKEN
                .authenticationProvider(authenticationProvider) // configura el proveedor de autenticación, que maneja la autenticación de usuarios
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class) // inserta el filtro JWT antes del filtro de autenticación por nombre de usuario y contraseña
                .authorizeHttpRequests(http -> {
                    //ENDPOINTS PUBLICOS
                    http.requestMatchers(HttpMethod.POST, "/auth/register" ).permitAll();
                    http.requestMatchers(HttpMethod.POST, "/auth/login" ).permitAll();
                    http.requestMatchers(HttpMethod.GET, "/auth/validate-token" ).permitAll();
                    http.requestMatchers(HttpMethod.POST, "/api/v1/usuarios/registrar" ).permitAll();
                    http.requestMatchers(HttpMethod.GET, "/api/v1/membresias" ).permitAll() ;
                    http.requestMatchers(HttpMethod.POST, "/api/v1/membresias" ).permitAll() ;
                    http.requestMatchers(HttpMethod.GET, "/api/v1/membresias/{id}" ).permitAll() ;
                    http.requestMatchers(HttpMethod.GET, "/api/v1/matriculas/activas" ).permitAll() ;
                    http.requestMatchers(HttpMethod.GET, "/api/v1/matriculas/filtrar" ).permitAll() ;
                    http.requestMatchers(HttpMethod.GET)
                            .hasRole(RolEnum.INVITADO.name());
                    //MENBRESIAS
                   /* http.requestMatchers(HttpMethod.GET,"/api/v1/menbresias").hasRole(RolEnum.ADMIN.name());
                    http.requestMatchers(HttpMethod.PUT,"/api/v1/menbresias").hasRole(RolEnum.ADMIN.name());
                    http.requestMatchers(HttpMethod.POST,"/api/v1/menbresias").hasRole(RolEnum.ADMIN.name());
                    http.requestMatchers(HttpMethod.DELETE,"/api/v1/menbresias/").hasRole(RolEnum.ADMIN.name());
                    */
                    //ENDPOINTS PRIVADOS

                    http.anyRequest().authenticated();
                })
                .exceptionHandling(exceptionConfig -> {
                    exceptionConfig.authenticationEntryPoint(authenticationEntryPoint); // 401 Unauthorized: token no válido o no proporcionado
                    exceptionConfig.accessDeniedHandler(accessDeniedHandler); //403 Forbidden: usuario autenticado pero no tiene permisos para acceder al recurso
                })
                .build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200" )); // Permite solicitudes desde el origen especificado
        configuration.setAllowedMethods(Arrays.asList("*" )); // Permite todos los métodos HTTP (GET, POST, PUT, DELETE, etc.)
        configuration.setAllowedHeaders(Arrays.asList("*" )); // Permite todos los encabezados (Content-Type, Authorization, X-Requested-With...)
        // Permite el uso de cookies, headers Authorization o credenciales en las solicitudes CORS.
        // (Esto es importante si usas JWT en Authorization o cookies de sesión).
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource(); // Crea un “source” que aplicará la configuración a determinadas rutas
        source.registerCorsConfiguration("/**", configuration); // Registra la configuración CORS para todas las rutas ("/**").
        return source;
    }
}
