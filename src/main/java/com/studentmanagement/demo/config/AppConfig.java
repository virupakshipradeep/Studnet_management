package com.studentmanagement.demo.config;

import com.studentmanagement.demo.Filter.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class AppConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)throws  Exception{
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/Authenticate", "/api/users/register").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));

//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/Authenticate", "/api/users/register").permitAll()
//
//                        // STUDENT endpoints
//                        .requestMatchers("/students/**").hasAnyAuthority("ADMIN", "USER")
//
//                        // COURSES
//                        .requestMatchers(HttpMethod.GET, "/courses/**").hasAnyAuthority("ADMIN", "USER") // allow view
//                        .requestMatchers(HttpMethod.POST, "/courses/**").hasAuthority("ADMIN")          // allow create
//                        .requestMatchers(HttpMethod.PUT, "/courses/**").hasAuthority("ADMIN")           // allow update
//                        .requestMatchers(HttpMethod.PATCH, "/courses/**").hasAuthority("ADMIN")         // allow partial update
//                        .requestMatchers(HttpMethod.DELETE, "/courses/**").hasAuthority("ADMIN")        // allow delete
//
//                        // ENROLLMENTS
//                        .requestMatchers("/enrollments/**").hasAnyAuthority("ADMIN", "USER")
//
//                        // everything else requires authentication
//                        .anyRequest().authenticated()
//                )
//
//                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);



        return http.build();
    }
//    @Bean
//    public UserDetailsService userDetailsService(){
//        return  new CustomerDetailService();
//    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder ){
        DaoAuthenticationProvider  daoAuthenticationProvider=new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return  new ProviderManager(daoAuthenticationProvider);
    }


}
