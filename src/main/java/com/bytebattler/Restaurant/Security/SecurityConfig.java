package com.bytebattler.Restaurant.Security;


import com.bytebattler.Restaurant.Filter.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
	private final CustomUserDetailsService customUserDetailsService;

	@Autowired
	SecurityConfig(CustomUserDetailsService customUserDetailsService) {
		this.customUserDetailsService = customUserDetailsService;
	}


	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.csrf(csrf -> csrf.ignoringRequestMatchers("/signup", "/signin", "/menu/addItem"))
				.authorizeHttpRequests((req) -> req
						.requestMatchers("/signup").permitAll()
						.requestMatchers("/signin").permitAll()
						.requestMatchers("/admin/**").permitAll()
						.requestMatchers("/menu/**").hasRole("Admin")
						.requestMatchers("/menu/getItem").hasRole("User")
						.requestMatchers("/order").hasRole("User")
						.requestMatchers("/payments").hasRole("Admin")
						.requestMatchers("/reservations/create", "/reservations/get", "/reservations/update", "/reservations/cancel").hasRole("User")
						.requestMatchers("/reservations/**").hasRole("Admin")
						.requestMatchers("/review/**").hasRole("User")
						.requestMatchers(HttpMethod.GET, "/review/").hasRole("Admin")
						.anyRequest().authenticated()
				)
				.authenticationManager(authenticationManager(http))
				.addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public JwtFilter jwtFilter() {
		return new JwtFilter();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}


	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
		return authenticationManagerBuilder
				.userDetailsService(customUserDetailsService)
				.passwordEncoder(passwordEncoder())
				.and()
				.build();
	}

}
