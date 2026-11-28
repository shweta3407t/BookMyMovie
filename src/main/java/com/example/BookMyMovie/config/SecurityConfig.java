package com.example.BookMyMovie.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
 import org.springframework.security.config.annotation.web.builders.HttpSecurity;
 import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.BookMyMovie.service.CustomUserDetailService;

@Configuration
public class SecurityConfig {
   @Bean
   public PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder();
   }

   //  @Bean
   //  public UserDetailsService userDetailsService() {
   //      return new  CustomUserDetailService();
   //  }

   @Bean
   public DaoAuthenticationProvider daoAuthenticationProvider(PasswordEncoder passwordEncoder,
         CustomUserDetailService customUserDetailService) {
      DaoAuthenticationProvider provider = new DaoAuthenticationProvider(customUserDetailService);
      return provider;
   }

   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity , DaoAuthenticationProvider provider ) {
      httpSecurity.csrf(csrf -> csrf.disable())
            .authenticationProvider(provider)
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth.requestMatchers("/api/movie/user/register", "/api/movie/role/**")
                  .permitAll()
                  .anyRequest().authenticated());

      return httpSecurity.build();
   }

}
