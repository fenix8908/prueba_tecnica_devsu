package com.devsu.clientes.infraestructura.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain crearCadenaFiltrosSeguridad(HttpSecurity seguridadHttp) throws Exception {
        seguridadHttp.csrf(configuracion -> configuracion.disable())
                .authorizeHttpRequests(autorizaciones -> autorizaciones.anyRequest().permitAll());
        return seguridadHttp.build();
    }

    @Bean
    PasswordEncoder cifradorContrasenas() {
        return new BCryptPasswordEncoder();
    }
}
