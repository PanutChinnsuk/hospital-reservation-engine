package com.panut.hospital_reservation_engine.infrastructure.security.config;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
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

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    private final UserSessionFilter userSessionFilter;

    public SecurityConfig(UserSessionFilter userSessionFilter) {
        this.userSessionFilter = userSessionFilter;
    }

    private String role(UserRoleEnum userRoleEnum) {
        return userRoleEnum.name();
    }

    public String adminOnly() {
        return role(UserRoleEnum.Administrator);
    }

    public Set<String> managerOnly() {
        return Set.of(adminOnly(),
                role(UserRoleEnum.Manager));
    }

    public Set<String> allRoles() {
        return Arrays.stream(UserRoleEnum.values())
                .map(r -> r.name())
                .collect(Collectors.toSet());
    }


    @Bean
    public SecurityFilterChain httpSecurity(HttpSecurity http) {
        return http.csrf(c -> c.disable())
                .formLogin(c -> c.disable())
                .logout(c -> c.disable())
                .rememberMe(c -> c.disable())
                .authorizeHttpRequests(a ->
                        a.requestMatchers("/auth/test").hasRole("Administrator")
                                .requestMatchers("/auth/ass/**").hasRole("Administrator")
                                .requestMatchers("/two-factor/**").hasRole("Administrator")
                                .requestMatchers("/auth/**").permitAll()
                                .anyRequest().authenticated())
                .sessionManagement(s -> s.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                ))
                .addFilterBefore(userSessionFilter, UsernamePasswordAuthenticationFilter.class)
                .build();



    }
}
