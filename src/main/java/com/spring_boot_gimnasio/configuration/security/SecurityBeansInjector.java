package com.spring_boot_gimnasio.configuration.security;

import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityBeansInjector {

    @Autowired
    private IUsuarioRepository repository;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        // Se utiliza para procesar solicitudes de autenticación. ej: login con jwt
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        // Aquí se puede configurar el proveedor de autenticación, como DaoAuthenticationProvider.
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userDetailsService());
        // Configura el proveedor de autenticación para usar un codificador de contraseñas y
        // un servicio de detalles de usuario específico.
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Este método proporciona el bean PasswordEncoder, que se utiliza para codificar y verificar contraseñas.
        // Aquí se puede usar BCryptPasswordEncoder u otro codificador de contraseñas
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Se utiliza para cargar detalles de usuario.
        // Aquí se puede implementar la lógica para cargar un usuario desde una base de datos
        return (username) -> {
            // Implementar la lógica para buscar el usuario por nombre de usuario (username)
            return repository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Email no encontrado"));
        };
    }
}
