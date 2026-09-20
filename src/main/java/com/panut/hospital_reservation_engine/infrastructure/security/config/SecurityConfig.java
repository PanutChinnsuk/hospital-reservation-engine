package com.panut.hospital_reservation_engine.infrastructure.security.config;

import com.panut.hospital_reservation_engine.infrastructure.security.jwt.filter.UserSessionFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    private final UserSessionFilter userSessionFilter;

    public SecurityConfig(UserSessionFilter userSessionFilter) {
        this.userSessionFilter = userSessionFilter;
    }

    @Bean
    public SecurityFilterChain httpSecurity(HttpSecurity http) {
        return http.csrf(c -> c.disable())
                .formLogin(c -> c.disable())
                .logout(c -> c.disable())
                .rememberMe(c -> c.disable())
                .authorizeHttpRequests(a ->
                        a.requestMatchers("/auth/test").hasRole("Administrator").
                        requestMatchers("/auth/ass/**").hasRole("Administrator")
                                .requestMatchers("/auth/**").permitAll()
                                .anyRequest().authenticated())
                .sessionManagement(s -> s.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                ))
                .addFilterBefore(userSessionFilter, UsernamePasswordAuthenticationFilter.class)
                .build();



    }
}
