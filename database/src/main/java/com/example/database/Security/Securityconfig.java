package com.example.database.Security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.database.service.DatabaseService;
@Configuration
public class Securityconfig {
   //  @Bean
   // public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
     //   return http
      //           .csrf(csrf -> csrf.disable())
       //          .authorizeHttpRequests(auth -> auth
        //                 .requestMatchers("/api/database/**").permitAll() 
         //                .anyRequest().authenticated()
           //      )
            //     .httpBasic(Customizer.withDefaults()) 
                 
           //      .build();
   // }

    private final JWTFilter filter;
    private final DatabaseService stuDetails;

    public Securityconfig(JWTFilter filter){
        this.filter=filter;
    }

    @Bean
    public PasswordEncoder encode(){
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                 .csrf(csrf -> csrf.disable())
                 .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                 .authorizeHttpRequests(auth->auth.requestMatchers("/auth/**").permitAll()
                 .anyRequest().authenticated()
                )
                 addFilterAfter(filter,DatabaseService.class)
                 .build();
    }
}
