package com.labourhand.config;

import com.labourhand.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.authenticationProvider(authenticationProvider());
        return authenticationManagerBuilder.build();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/labourhand/", "/labourhand/index", "/labourhand/home").permitAll()
                        .requestMatchers("/labourhand/api/auth/register", "/labourhand/api/auth/login").permitAll()
                        .requestMatchers("/labourhand/api/projects/open", "/labourhand/api/projects/location/**").permitAll()
                        .requestMatchers("/labourhand/api/workers/**").permitAll()
                        .requestMatchers("/labourhand/css/**", "/labourhand/js/**", "/labourhand/images/**").permitAll()
                        .requestMatchers("/labourhand/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/labourhand/login")
                        .loginProcessingUrl("/labourhand/api/auth/login-process")
                        .defaultSuccessUrl("/labourhand/dashboard", true)
                        .failureUrl("/labourhand/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/labourhand/logout")
                        .logoutSuccessUrl("/labourhand/")
                        .permitAll()
                );

        return http.build();
    }

}