package com.example.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.example.security.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private CustomUserDetailsService userDetailsService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.authorizeHttpRequests(auth -> auth

						.requestMatchers("/login", "/invoices/**").permitAll()

						.requestMatchers("/create-lead", "/save-lead").hasAnyRole("ADMIN", "SALES_EXECUTIVE")

						.requestMatchers("/create-opportunity", "/save-opportunity")
						.hasAnyRole("ADMIN", "SALES_EXECUTIVE")

						.requestMatchers("/send-invoice").hasAnyRole("ADMIN", "SALES_EXECUTIVE")

						.requestMatchers("/view-leads").hasAnyRole("ADMIN", "SALES_HEAD")

						.requestMatchers("/invoices/**").permitAll()

						.requestMatchers("/view-opportunities").hasAnyRole("ADMIN", "SALES_HEAD")

						.requestMatchers("/view-invoices").hasAnyRole("ADMIN", "SALES_HEAD", "SALES_EXECUTIVE")

						.requestMatchers("/dashboard").authenticated()

						.anyRequest().authenticated())

				.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/doLogin")
						.defaultSuccessUrl("/dashboard", true).permitAll())

				.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login"));

		return http.build();
	}
}