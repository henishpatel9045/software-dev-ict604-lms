package com.edutech.course.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/courses/**").hasAnyRole("STUDENT","INSTRUCTOR","ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/courses").hasAnyRole("INSTRUCTOR","ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/courses/**").hasAnyRole("INSTRUCTOR","ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/courses/**").hasAnyRole("INSTRUCTOR","ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic();

        return http.build();
    }

    @Bean
    public UserDetailsService users() {
        UserDetails student = User.withUsername("student")
                .password("studentpass")
                .roles("STUDENT")
                .build();
        UserDetails instructor = User.withUsername("instructor")
                .password("instructorpass")
                .roles("INSTRUCTOR")
                .build();
        UserDetails admin = User.withUsername("admin")
                .password("adminpass")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(student, instructor, admin);
    }

    // For demo only: NoOpPasswordEncoder (plain text). DO NOT USE in production.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}
