package com.libraryseat.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import com.libraryseat.security.JwtAuthenticationFilter;
import com.libraryseat.security.JwtService;

@Configuration
@EnableWebSecurity
public class AppConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtService jwtService) throws Exception {

		http.csrf(csrf -> csrf.disable()).cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/seats").permitAll()
						.requestMatchers(HttpMethod.POST, "/api/seats").hasRole("ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/seats/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.PUT, "/api/seats/**").authenticated()
						.requestMatchers("/api/seats/**", "/api/me").authenticated().anyRequest().permitAll())
				.addFilterBefore(new JwtAuthenticationFilter(jwtService), BasicAuthenticationFilter.class);

		return http.build();
	}

	private CorsConfigurationSource corsConfigurationSource() {
		return request -> {
			CorsConfiguration config = new CorsConfiguration();
			config.setAllowedOrigins(Arrays.asList("http://localhost:5173"));
			config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
			config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With"));
			config.setExposedHeaders(Arrays.asList("Authorization"));
			config.setAllowCredentials(true);
			config.setMaxAge(3600L);
			return config;
		};
	}

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
