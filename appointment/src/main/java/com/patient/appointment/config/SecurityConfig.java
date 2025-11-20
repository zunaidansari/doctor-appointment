package com.patient.appointment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable for API; enable if you add CSRF protection
                .cors(Customizer.withDefaults())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // allow unauthenticated access to signup/login and doctor listing/slots
                        .requestMatchers("/api/auth/**", "/api/doctors/**").permitAll()
                        // allow H2 console if you use it (optional)
                        .requestMatchers("/h2-console/**").permitAll()
                        // other endpoints are allowed — controllers check token header themselves
                        .anyRequest().permitAll()
                )
                // disable default login form
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable());

        // Allow H2 console frames (if using H2 for debugging)
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
