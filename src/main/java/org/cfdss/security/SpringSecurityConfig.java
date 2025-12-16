package org.cfdss.security;

import org.cfdss.services.RoleBasedAuthSuccessHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SpringSecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.httpBasic(withDefaults());
        http.csrf(AbstractHttpConfigurer::disable);
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/js/**", "/login").permitAll()
                        .requestMatchers("/calculatoare-editor-page/**").hasRole("EDITOR")
                        .requestMatchers(HttpMethod.GET, "/Adauga").hasRole("EDITOR")
                        .requestMatchers(HttpMethod.POST, "/Salveaza").hasRole("EDITOR")
                        .requestMatchers(HttpMethod.GET, "/Editeaza/**").hasRole("EDITOR")
                        .requestMatchers(HttpMethod.GET, "/Sterge/**").hasRole("EDITOR")
                        .requestMatchers("/calculatoare-user-page/**").hasAnyRole("USER", "EDITOR")
                        .requestMatchers(HttpMethod.POST, "/operatii").authenticated()
                        .anyRequest().denyAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler(new RoleBasedAuthSuccessHandler())
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
