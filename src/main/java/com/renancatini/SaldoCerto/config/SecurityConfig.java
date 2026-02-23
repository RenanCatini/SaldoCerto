package com.renancatini.SaldoCerto.config;

import com.renancatini.SaldoCerto.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;




// Classe que centraliza ordens de segurança
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    UsuarioService usuarioService;

    @Bean   // Criptografa a senha
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Libera recursos estáticos (CSS, JS, Imagens)
                        .requestMatchers("/css/**", "/js/**", "/vendor/**", "/assets/**", "/favicon.ico").permitAll()

                        // Libera as páginas públicas do teu projeto
                        .requestMatchers("/", "/login/**", "/registrar/**").permitAll()

                        // Bloqueia todo o resto
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/sair") // O Spring espera um POST aqui por padrão
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .rememberMe(remember -> remember
                        .userDetailsService(usuarioService) // O seu serviço de busca
                        .key("ChaveSenhaCookie")
                        .tokenValiditySeconds(86400 * 7)
                );

        return http.build();
    }
}
