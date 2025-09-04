package ru.netology.hibernate_persons_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(
        securedEnabled = true,      // для @Secured
        jsr250Enabled = true,       // для @RolesAllowed
        prePostEnabled = true       // для @PreAuthorize/@PostAuthorize
)
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails reader = User.withUsername("reader")
                .password("{noop}password")
                .roles("READ")
                .build();

        UserDetails writer = User.withUsername("writer")
                .password("{noop}password")
                .roles("WRITE")
                .build();

        UserDetails deleter = User.withUsername("deleter")
                .password("{noop}password")
                .roles("DELETE")
                .build();

        return new InMemoryUserDetailsManager(reader, writer, deleter);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.permitAll())
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}

