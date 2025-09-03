package ru.netology.hibernate_persons_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // доступ без авторизации
                        .requestMatchers("/persons/by-city", "/public/**").permitAll()
                        // всё остальное требует авторизации
                        .anyRequest().authenticated()
                )
                // форма логина по умолчанию
                .formLogin(form -> form.permitAll())
                // logout доступен всем
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}

