package com.shutterwave.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    // Demo users (swap to DB later if you want)
    @Bean
    public UserDetailsService userDetailsService() {
        InMemoryUserDetailsManager uds = new InMemoryUserDetailsManager();

        uds.createUser(User.withUsername("user")
                .password("{noop}user123")   // {noop} = no encoding (demo)
                .roles("USER")
                .build());

        uds.createUser(User.withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build());

        return uds;
    }

    @Bean
    public AuthenticationSuccessHandler authSuccessHandler() {
        return new RoleBasedSuccessHandler();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // public pages
                        .requestMatchers("/", "/home", "/booking", "/booking/**", "/images/**", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/login").permitAll()

                        // admin pages
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // anything else -> authenticated
                        .anyRequest().authenticated()
                )

                .formLogin(login -> login
                        .loginPage("/")              // GET renders our login page
                        .loginProcessingUrl("/login")     // POST is handled by Spring Security
                        .successHandler(authSuccessHandler())
                        .failureUrl("/login?error")
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/home?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                .rememberMe(Customizer.withDefaults());

        return http.build();
    }
}
