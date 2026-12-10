package com.excelr.ExcelrSeptJFSD.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	//for password encryption
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	    //bcryptpasswordencoder is hasing mechanism ,why this mechanism what are the other mechanisms available 
	    
	}
	
	
//currentaly in memory creation ,later we will replace from database  
	@Bean
	public UserDetailsService userDetailsService(
	        PasswordEncoder passwordEncoder) {

	    UserDetails admin = User.builder()
	            .username("admin")
	            .password(passwordEncoder.encode("admin123"))
	            .roles("ADMIN")
	            .build();

	    UserDetails customer = User.builder()
	            .username("customer")
	            .password(passwordEncoder.encode("customer123"))
	            .roles("CUSTOMER")
	            .build();

	    return new InMemoryUserDetailsManager(admin, customer);
	}
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
	        throws Exception {

	    http
	        .csrf(csrf -> csrf.disable())

	        .authorizeHttpRequests(auth -> auth

	            .requestMatchers(HttpMethod.GET, "/products/**")
	            .hasAnyRole("ADMIN", "CUSTOMER")

	            .requestMatchers(HttpMethod.POST, "/products/**")
	            .hasRole("ADMIN")

	            .requestMatchers(HttpMethod.PUT, "/products/**")
	            .hasRole("ADMIN")

	            .requestMatchers(HttpMethod.DELETE, "/products/**")
	            .hasRole("ADMIN")

	            .anyRequest().authenticated()
	        )

	        .httpBasic(Customizer.withDefaults());

	    return http.build();
	}

}

