package com.example.wellness;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // OpenAPI/Swagger endpoints protected only to ADMIN
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**", "/swagger-resources/**").hasRole("ADMIN")
                        // actuator metrics we may want to allow Prometheus to scrape without auth depending on setup
                        .requestMatchers("/actuator/prometheus").permitAll() // optional
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.decoder(jwtDecoder())) // use a JwtDecoder bean
                )
                .csrf(csrf -> csrf.disable()); // disable CSRF for simplicity

        return http.build();
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        // Point to your Keycloak realm's JWKS endpoint
        return NimbusJwtDecoder.withJwkSetUri("http://keycloak:8080/realms/gbc-wellness/protocol/openid-connect/certs").build();
    }
}

