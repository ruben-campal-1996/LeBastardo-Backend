package com.quadstacksolutions.lebastardo_food.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// Permite consultar enlaces de imágenes y mantiene el resto de rutas autenticadas.
@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, @Value("${api-endpoint}") String apiEndpoint)
			throws Exception {
		return http.authorizeHttpRequests(authorize -> authorize
				.requestMatchers(HttpMethod.GET, apiEndpoint + "/images/url").permitAll()
				.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults())
				.build();
	}
}
