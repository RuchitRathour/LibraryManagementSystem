package com.LibraryManagementSystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; // ✅ IMPORTANT
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        
                        .requestMatchers("/login").permitAll()

                        
                        .requestMatchers("/dashboard").hasAnyRole("USER", "ADMIN")

                        
                        .requestMatchers(HttpMethod.GET, "/books")
                        .hasAnyRole("USER", "ADMIN")

                       
                        .requestMatchers(HttpMethod.POST, "/books")
                        .hasRole("ADMIN")

                        
                        .requestMatchers(HttpMethod.PUT, "/books/**")
                        .hasRole("ADMIN")

                       
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    
    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("1234")
                .roles("ADMIN")
                .build();

        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("1111")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }
}
