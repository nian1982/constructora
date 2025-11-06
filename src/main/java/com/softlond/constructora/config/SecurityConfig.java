package com.softlond.constructora.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.softlond.constructora.service.serviceImpl.UserServiceImpl;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final UserServiceImpl userService;

    public SecurityConfig(UserServiceImpl userService) {
        this.userService = userService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Endpoints públicos de autenticación
                .requestMatchers("/auth/**").permitAll()
                
                // Solo arquitecto puede crear
                .requestMatchers(HttpMethod.POST,
                    "/solicitudes",
                    "/tipo-construccion",
                    "/construcciones",
                    "/materiales"
                ).hasRole("ARQUITECTO")

                // Todos los demás (GET, etc.) pueden ser accedidos por cualquier autenticado
                .anyRequest().authenticated()
            )
            .userDetailsService(userService)
            .httpBasic(httpBasic -> {}); // login básico (para Postman)
        return http.build();
    }


    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //     http
    //             .csrf(csrf -> csrf.disable())
    //             .authorizeHttpRequests(auth -> auth
    //                     // Solo arquitecto puede crear
    //                     .requestMatchers("/solicitudes/**", "/tipo-construccion/**", "/construcciones/**",
    //                             "/materiales/**")
    //                     .hasRole("ARQUITECTO")
    //                     // Los demás endpoints (GET) los puede usar cualquiera autenticado
    //                     .anyRequest().authenticated())
    //             .userDetailsService(userService)
    //             .httpBasic(httpBasic -> {
    //             }); // login básico

    //     return http.build();
    // }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
