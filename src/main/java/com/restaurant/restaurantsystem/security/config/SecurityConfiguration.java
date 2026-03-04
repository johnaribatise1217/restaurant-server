package com.restaurant.restaurantsystem.security.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.restaurant.restaurantsystem.security.jwt.AuthenticationTokenFilter;
import com.restaurant.restaurantsystem.security.jwt.JwtEntryPoint;
import com.restaurant.restaurantsystem.security.user.AdminUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {

  private static final List<String> SECURED_URLS = List.of(
    "/api/v1/carts/**", "/api/v1/cartItems/**", "/api/v1/products/product/**", "/api/v1/products/by/**", "/api/v1/users/{userId}/**",
    "/api/v1/orders/**", "/api/v1/images/**"
  );

  @Autowired
  private AdminUserDetailsService adminUserDetailsService;
  @Autowired
  private JwtEntryPoint jwtEntryPoint;
  @Autowired
  private AuthenticationTokenFilter tokenFilter;

  @Autowired
  public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
    auth
    .userDetailsService(adminUserDetailsService)
    .passwordEncoder(passwordEncoder());
  }

  @Bean
  PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
  }

  @Bean
  UserDetailsService userDetailsService(){
    return adminUserDetailsService;
  }

  @Bean
  AuthenticationManager authenticationManager(AuthenticationConfiguration config)
   throws Exception{
    return config.getAuthenticationManager();
  }

  @Bean
  AuthenticationProvider authenticationProvider(){
    DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService());
    authenticationProvider.setPasswordEncoder(passwordEncoder());
    return authenticationProvider;
  }

  @Bean
  @SuppressWarnings("unused")
  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
    http
    .csrf(AbstractHttpConfigurer::disable)
    .authorizeHttpRequests(request -> request.requestMatchers(SECURED_URLS.toArray(String[] :: new)).authenticated()
      .anyRequest().permitAll()
    )
    .exceptionHandling(
      exception -> exception.authenticationEntryPoint(jwtEntryPoint)
    )
    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
    http.authenticationProvider(authenticationProvider());
    http.addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }
}
