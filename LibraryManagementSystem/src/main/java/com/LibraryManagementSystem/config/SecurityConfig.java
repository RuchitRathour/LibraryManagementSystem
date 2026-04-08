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
                        // 👇 login page sab ke liye open
                        .requestMatchers("/login").permitAll()

                        // 👇 dashboard
                        .requestMatchers("/dashboard").hasAnyRole("USER", "ADMIN")

                        // 👇 GET → USER + ADMIN (sirf dekh sakte hain)
                        .requestMatchers(HttpMethod.GET, "/books")
                        .hasAnyRole("USER", "ADMIN")

                        // 👇 POST → ADMIN ONLY (add book)
                        .requestMatchers(HttpMethod.POST, "/books")
                        .hasRole("ADMIN")

                        // 👇 PUT → ADMIN ONLY (issue/return)
                        .requestMatchers(HttpMethod.PUT, "/books/**")
                        .hasRole("ADMIN")

                        // 👇 baaki sab secure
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

    // 👤 USERS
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