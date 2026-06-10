package org.example.authendications;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/", "/index.html").permitAll()  // ✅ allow these
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form.disable()); // ❗ VERY IMPORTANT

        return http.build();
    }
}