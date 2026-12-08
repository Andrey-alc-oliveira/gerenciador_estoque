package com.andrey.gerenciador_estoque.config;



import com.andrey.gerenciador_estoque.service.AutenticacaoService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;



@Configuration 
@EnableWebSecurity
public class SecurityConfig {

private final AutenticacaoService autenticacaoService;

public SecurityConfig(AutenticacaoService autenticacaoService) {
    this.autenticacaoService = autenticacaoService;
}

    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
            http
                .authorizeHttpRequests(auth -> auth.requestMatchers("/css/**", "/js/**", "/images/**", "/h2-console/**").permitAll()
                
                    .requestMatchers("/produtos/novo/**","/produtos/entrada/**", "/movimentacoes/baixa-especial/**")
                        .hasRole("GERENTE_ESTOQUE")
                    
                    .requestMatchers("/movimentacoes/venda/**")
                        .hasRole("CAIXA")

                    .anyRequest().authenticated()
            ).formLogin(Customizer.withDefaults())
            .logout(Customizer.withDefaults())
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            .csrf(csfr -> csfr.ignoringRequestMatchers("/h2-console/**"));
    
            return http.build();
        }
}
