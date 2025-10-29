package com.TranAn.discovery_server.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Value("${eureka.username}")
    private String username;
    @Value("${eureka.password}")
    private String password;

    // ✅ Cấu hình Security Filter Chain (HIỆN ĐẠI NHẤT)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                // Tắt CSRF (chỉ dành cho Eureka - production nên bật lại)
                .csrf(AbstractHttpConfigurer::disable)

                // Cấu hình authorization với lambda expressions
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/eureka/**").permitAll()  // Public access cho Eureka
                        .anyRequest().authenticated()               // Các endpoint khác cần auth
                )

                // HTTP Basic Authentication
                .httpBasic(Customizer.withDefaults())

                // Form Login (tùy chọn - nếu cần UI)
                .formLogin(AbstractHttpConfigurer::disable)

                .build();
    }

    // ✅ Cấu hình User Details Service (HIỆN ĐẠI NHẤT)
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
                .username("eureka")
                .password("{noop}password")  // {noop} = No Password Encoding (chỉ cho demo)
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}